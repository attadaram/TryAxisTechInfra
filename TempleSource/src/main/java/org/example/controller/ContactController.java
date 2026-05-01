package org.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/contact")
public class ContactController {

    @GetMapping({"", "/"})
    public String contact(@RequestParam(required = false) Boolean sent, Model model) {
        model.addAttribute("pageTitle", "Contact Us – SRRP Portal");
        model.addAttribute("sent", sent != null && sent);
        return "contact";
    }

    @PostMapping("/message")
    public String message() {
        return "redirect:/contact?sent=true";
    }
}
