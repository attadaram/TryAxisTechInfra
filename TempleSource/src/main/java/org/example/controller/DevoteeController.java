package org.example.controller;

import org.example.model.Devotee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/devotee")
public class DevoteeController {

    @GetMapping("/register")
    public String register(@RequestParam(required = false) Boolean registered, Model model) {
        model.addAttribute("pageTitle", "Become a Devotee – SRRP Portal");
        model.addAttribute("registered", registered != null && registered);
        model.addAttribute("gothrams", List.of(
            "Atri", "Bharadwaja", "Gautama", "Harita", "Jamadagni", "Kashyapa",
            "Koundinya", "Parashara", "Sandilya", "Srivatsa", "Vashishtha",
            "Vishwamitra", "Other"
        ));
        model.addAttribute("states", List.of(
            "Alabama","Alaska","Arizona","Arkansas","California","Colorado","Connecticut",
            "Delaware","Florida","Georgia","Hawaii","Idaho","Illinois","Indiana","Iowa",
            "Kansas","Kentucky","Louisiana","Maine","Maryland","Massachusetts","Michigan",
            "Minnesota","Mississippi","Missouri","Montana","Nebraska","Nevada","New Hampshire",
            "New Jersey","New Mexico","New York","North Carolina","North Dakota","Ohio",
            "Oklahoma","Oregon","Pennsylvania","Rhode Island","South Carolina","South Dakota",
            "Tennessee","Texas","Utah","Vermont","Virginia","Washington","West Virginia",
            "Wisconsin","Wyoming"
        ));
        return "devotee/register";
    }

    @PostMapping("/register")
    public String doRegister() {
        return "redirect:/devotee/login?registered=true";
    }

    @GetMapping("/login")
    public String login(@RequestParam(required = false) Boolean registered, Model model) {
        model.addAttribute("pageTitle", "Devotee Login – SRRP Portal");
        model.addAttribute("registered", registered != null && registered);
        return "devotee/login";
    }

    @PostMapping("/login")
    public String doLogin() {
        return "redirect:/devotee/profile";
    }

    @GetMapping("/profile")
    public String profile(Model model) {
        model.addAttribute("pageTitle", "My Profile – SRRP Portal");
        model.addAttribute("devotee", new Devotee(
            "Ramesh Kumar", "ramesh.kumar@email.com", "+1 (703) 555-0123",
            "Sterling", "Virginia", "SRRP-2024-00142", "March 10, 2024", "Annual Member"
        ));
        model.addAttribute("recentDonations", List.of(
            new Object[]{"Apr 20, 2026", "Annadanam Sponsor", "$51.00", "Completed"},
            new Object[]{"Apr 5, 2026", "Sri Rama Abhishekam", "$116.00", "Completed"},
            new Object[]{"Mar 15, 2026", "Rama Navami Donation", "$251.00", "Completed"}
        ));
        return "devotee/profile";
    }

    @GetMapping("/logout")
    public String logout() {
        return "redirect:/";
    }
}
