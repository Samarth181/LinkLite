package com.linklite.controller;

import com.linklite.service.LinkService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
public class RedirectController {

    private final LinkService linkService;

    public RedirectController(LinkService linkService) {
        this.linkService = linkService;
    }

    // Public. The regex only matches 6-character codes so this route doesn't swallow other URLs.
    // 302 (temporary) is used so browsers don't cache the redirect, otherwise clicks would not be counted.
    @GetMapping("/{code:[A-Za-z0-9]{6}}")
    public ResponseEntity<Void> redirect(@PathVariable String code) {
        String target = linkService.resolve(code);
        return ResponseEntity.status(HttpStatus.FOUND).location(URI.create(target)).build();
    }
}
