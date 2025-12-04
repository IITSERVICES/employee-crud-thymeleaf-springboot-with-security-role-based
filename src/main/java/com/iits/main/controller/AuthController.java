package com.iits.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.iits.main.dto.UserRegistrationDto;
import com.iits.main.service.CustomUserDetailsService;

@Controller
public class AuthController {

    @Autowired
    private CustomUserDetailsService userService;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new UserRegistrationDto());
        return "register";
    }

    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/register/save")
    public String registerUser(@ModelAttribute("user") UserRegistrationDto dto, Model model) {
        try {
        	System.out.println(dto+"<---");
            userService.registerUser(dto, passwordEncoder);
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "register";
        }
        return "redirect:/login";
    }


    @GetMapping("/role-home")
    public String forwardBasedOnRole() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
          System.out.println("AUTH:"+auth.getName());
          auth.getAuthorities().forEach(System.out::print);
        if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
            return "redirect:/admin/home";
        }

        return "redirect:/user/home";
    }
    
    
    
}
