package com.asustec.gestionvente.controllers;

import com.asustec.gestionvente.security.JwtFilter;
import com.asustec.gestionvente.security.JwtUtil;
import com.asustec.gestionvente.services.UsersService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/auth")
public class AuthUsers {

    private final JwtUtil jwtUtil;
    private final UsersService usersService;

    public AuthUsers(JwtUtil jwtUtil, UsersService usersService) {
        this.jwtUtil = jwtUtil;
        this.usersService = usersService;
    }

    @GetMapping
    public String pageLogin() {
        return "index";
    }

    @PostMapping("/login")
    public String login(@RequestParam String login,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {

        if (usersService.verifyUsers(login, password)) {
            String token = jwtUtil.generateToken(login);
            session.setAttribute(JwtFilter.SESSION_TOKEN_KEY, token);
            return "redirect:/produits";
        }

        model.addAttribute("error", "Login ou mot de passe incorrect");
        return "index";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/auth";
    }
}
