package com.jefferson.security_oauth2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ErrorController {

    @GetMapping("/error/unauthorized")
    public String unauthorized(Model model) {
        model.addAttribute("message", "You aren't authorized. Please, log in via GitHub.");
        return "/error/unauthorized";
    }

    @GetMapping("/error/forbidden")
    public String forbidden(Model model) {
        model.addAttribute("message", "You do not have sufficient permissions to access this page.");
        return "/error/forbidden";
    }

    @GetMapping("/error/token")
    public String tokenError(Model model) {
        model.addAttribute("message", "Authentication error: token is invalid or expired.");
        return "/error/token";
    }
}
