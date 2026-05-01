package org.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/youth")
public class YouthController {

    @GetMapping({"", "/"})
    public String youth(@RequestParam(required = false) Boolean success, Model model) {
        model.addAttribute("pageTitle", "Youth Programs – SRRP Portal");
        model.addAttribute("success", success != null && success);
        model.addAttribute("programs", List.of(
            "Veda Pathashala (Vedic Chanting)",
            "Sanskrit Language Classes",
            "Yoga & Meditation for Kids",
            "Bhajan & Devotional Singing",
            "Indian Classical Dance (Bharatanatyam)",
            "Cultural Arts & Crafts",
            "Ramayana & Puranas Study",
            "Youth Leadership Program"
        ));
        model.addAttribute("ageGroups", List.of("6–8 years", "9–12 years", "13–16 years", "17–20 years"));
        model.addAttribute("batches", List.of("Morning (Sat/Sun 9–11 AM)", "Evening (Mon/Wed/Fri 5–7 PM)", "Weekend Only (Sat 3–5 PM)"));
        return "youth";
    }

    @PostMapping("/register")
    public String register() {
        return "redirect:/youth?success=true";
    }
}
