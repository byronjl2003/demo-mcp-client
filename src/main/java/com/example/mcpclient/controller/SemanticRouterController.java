package com.example.mcpclient.controller;

import com.example.mcpclient.service.SemanticRouterService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SemanticRouterController {

    private final SemanticRouterService semanticRouterService;

    public SemanticRouterController(SemanticRouterService semanticRouterService) {
        this.semanticRouterService = semanticRouterService;
    }

    @PostMapping("/route")
    public String route(@RequestBody String prompt) {
        return semanticRouterService.route(prompt);
    }
}
