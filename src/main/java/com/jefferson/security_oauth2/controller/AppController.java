package com.jefferson.security_oauth2.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AppController {

    @GetMapping("/")
    public String oauth2LoginPage(Authentication authentication) {

        if (authentication != null && authentication.isAuthenticated()) {
            return "redirect:/user";
        }

        return "index";
    }

    @GetMapping("/user")
    public String userPage(@AuthenticationPrincipal OAuth2User oAuth2User, Model model) {

        if (oAuth2User == null) {
            return "redirect:/";
        }

        model.addAttribute("name", oAuth2User.getAttribute("name"));
        model.addAttribute("login", oAuth2User.getAttribute("login"));
        model.addAttribute("id", oAuth2User.getAttribute("id"));
        model.addAttribute("email", oAuth2User.getAttribute("email"));

        return "user";
    }
}
