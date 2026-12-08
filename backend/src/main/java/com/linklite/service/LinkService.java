package com.linklite.service;

import com.linklite.dto.Records.LinkRequest;
import com.linklite.dto.Records.LinkResponse;
import com.linklite.dto.Records.UserResponse;
import com.linklite.exception.ApiException;
import com.linklite.model.Link;
import com.linklite.model.User;
import com.linklite.repository.LinkRepository;
import com.linklite.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.net.URI;
import java.net.URISyntaxException;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LinkService {

    private static final String ALPHABET =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final int CODE_LENGTH = 6;

    private final LinkRepository links;
    private final UserRepository users;
    private final String baseUrl;
    private final SecureRandom random = new SecureRandom();

    public LinkService(LinkRepository links, UserRepository users,
                       @Value("${app.base-url}") String baseUrl) {
        this.links = links;
        this.users = users;
        this.baseUrl = baseUrl;
    }

    public LinkResponse create(String username, LinkRequest req) {
        User owner = findUser(username);
        String longUrl = req.longUrl() == null ? "" : req.longUrl().trim();

        if (!isValidUrl(longUrl)) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Enter a valid http or https URL");
        }
        if (req.expiresAt() != null && !req.expiresAt().isAfter(LocalDateTime.now())) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Expiry date must be in the future");
        }

        Link link = new Link(generateCode(), longUrl, owner, req.expiresAt());
        return toResponse(links.save(link));
    }

    public List<LinkResponse> myLinks(String username) {
        User owner = findUser(username);
        return links.findByOwnerIdOrderByCreatedAtDesc(owner.getId())
                .stream().map(this::toResponse).toList();
    }

    public List<LinkResponse> allLinks() {
        return links.findAllByOrderByCreatedAtDesc().stream().map(this::toResponse).toList();
    }

    public List<UserResponse> allUsers() {
        return users.findAll().stream()
                .map(u -> new UserResponse(u.getId(), u.getUsername(), u.getRole(), u.getCreatedAt()))
                .toList();
    }

    // A user may delete only their own links.
    public void deleteMine(String username, String code) {
        Link link = findLink(code);
        if (!link.getOwner().getUsername().equals(username)) {
            throw new ApiException(HttpStatus.FORBIDDEN, "You can only delete your own links");
        }
        links.delete(link);
    }

    // Admin may delete any link.
    public void deleteAny(String code) {
        links.delete(findLink(code));
    }

    // Used by the public redirect. Unknown -> 404, expired -> 410, otherwise count the click.
    @Transactional
    public String resolve(String code) {
        Link link = findLink(code);
        if (isExpired(link)) {
            throw new ApiException(HttpStatus.GONE, "This link has expired");
        }
        links.incrementClicks(code);
        return link.getLongUrl();
    }

    // Pick a random 6-character code. If it is already taken, pick another.
    // SecureRandom makes codes hard to guess one-by-one.
    private String generateCode() {
        String code;
        do {
            StringBuilder sb = new StringBuilder(CODE_LENGTH);
            for (int i = 0; i < CODE_LENGTH; i++) {
                sb.append(ALPHABET.charAt(random.nextInt(ALPHABET.length())));
            }
            code = sb.toString();
        } while (links.existsById(code));
        return code;
    }

    private boolean isValidUrl(String url) {
        if (url.isEmpty() || url.length() > 2048) return false;
        try {
            URI uri = new URI(url);
            String scheme = uri.getScheme();
            return uri.getHost() != null
                    && ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme));
        } catch (URISyntaxException e) {
            return false;
        }
    }

    private boolean isExpired(Link link) {
        return link.getExpiresAt() != null && link.getExpiresAt().isBefore(LocalDateTime.now());
    }

    private User findUser(String username) {
        return users.findByUsername(username)
                .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "Please sign in again"));
    }

    private Link findLink(String code) {
        return links.findById(code)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Link not found"));
    }

    private LinkResponse toResponse(Link l) {
        return new LinkResponse(l.getCode(), baseUrl + "/" + l.getCode(), l.getLongUrl(),
                l.getClickCount(), l.getCreatedAt(), l.getExpiresAt(),
                isExpired(l), l.getOwner().getUsername());
    }
}
