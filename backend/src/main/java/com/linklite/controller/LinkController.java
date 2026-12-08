package com.linklite.controller;

import com.linklite.dto.Records.LinkRequest;
import com.linklite.dto.Records.LinkResponse;
import com.linklite.service.LinkService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/links")
public class LinkController {

    private final LinkService linkService;

    public LinkController(LinkService linkService) {
        this.linkService = linkService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LinkResponse create(@RequestBody LinkRequest req, Authentication auth) {
        return linkService.create(auth.getName(), req);
    }

    @GetMapping
    public List<LinkResponse> mine(Authentication auth) {
        return linkService.myLinks(auth.getName());
    }

    @DeleteMapping("/{code}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String code, Authentication auth) {
        linkService.deleteMine(auth.getName(), code);
    }
}
