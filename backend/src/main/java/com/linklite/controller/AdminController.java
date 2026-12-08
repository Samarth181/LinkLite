package com.linklite.controller;

import com.linklite.dto.Records.LinkResponse;
import com.linklite.dto.Records.UserResponse;
import com.linklite.service.LinkService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// SecurityConfig already restricts /api/admin/** to ADMIN, so no role checks are needed here.
@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final LinkService linkService;

    public AdminController(LinkService linkService) {
        this.linkService = linkService;
    }

    @GetMapping("/users")
    public List<UserResponse> users() {
        return linkService.allUsers();
    }

    @GetMapping("/links")
    public List<LinkResponse> links() {
        return linkService.allLinks();
    }

    @DeleteMapping("/links/{code}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String code) {
        linkService.deleteAny(code);
    }
}
