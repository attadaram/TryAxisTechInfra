package org.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class DonateController {

    record DonationOption(String id, String name, String description, int amount, String emoji) {}

    @GetMapping("/donate")
    public String donate(@RequestParam(required = false) Boolean success, Model model) {
        model.addAttribute("pageTitle", "Donate – SRRP Portal");
        model.addAttribute("success", success != null && success);
        model.addAttribute("generalOptions", List.of(
            new DonationOption("annakoodam", "Annadanam Sponsor", "Feed 50 devotees with prasadam for one day", 51, "🍚"),
            new DonationOption("abhishekam", "Abhishekam Seva", "Sponsor daily abhishekam for the deity", 116, "🪔"),
            new DonationOption("flowers", "Pushpa Seva", "Daily flower decoration for the sanctum", 51, "🌸"),
            new DonationOption("lamp", "Deepa Seva", "Keep the divine lamp burning for one week", 101, "💡"),
            new DonationOption("education", "Veda Pathashala", "Support one child's Vedic education for a month", 201, "📚"),
            new DonationOption("temple", "Temple Development", "Contribute to temple maintenance and construction", 1001, "🛕")
        ));
        model.addAttribute("presetAmounts", List.of(11, 51, 101, 251, 501, 1001));
        return "donate";
    }

    @PostMapping("/donate/general")
    public String donateGeneral() {
        return "redirect:/donate?success=true";
    }

    @PostMapping("/donate/seva")
    public String donateSeva() {
        return "redirect:/donate?success=true";
    }
}
