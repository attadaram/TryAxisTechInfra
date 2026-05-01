package org.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/volunteer")
public class VolunteerController {

    @GetMapping({"", "/"})
    public String volunteer(@RequestParam(required = false) Boolean success, Model model) {
        model.addAttribute("pageTitle", "Volunteer – SRRP Portal");
        model.addAttribute("success", success != null && success);
        model.addAttribute("departments", List.of(
            "Annadanam Seva (Food Service)",
            "Temple Security & Crowd Management",
            "Decoration & Flower Seva",
            "Digital Media & Photography",
            "Reception & Visitor Assistance",
            "Youth Wing & Children Programs",
            "Vedic Education Support",
            "Event Coordination",
            "Fundraising & Outreach",
            "Administrative Support"
        ));
        model.addAttribute("availability", List.of(
            "Weekdays Only", "Weekends Only", "Both Weekdays & Weekends",
            "Festivals & Special Events Only", "Flexible / On-Call"
        ));
        return "volunteer";
    }

    @PostMapping("/register")
    public String register() {
        return "redirect:/volunteer?success=true";
    }
}
