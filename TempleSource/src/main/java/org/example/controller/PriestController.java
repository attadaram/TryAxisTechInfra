package org.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/priest")
public class PriestController {

    @GetMapping({"", "/"})
    public String priest(@RequestParam(required = false) Boolean submitted, Model model) {
        model.addAttribute("pageTitle", "Priest Services – SRRP Portal");
        model.addAttribute("submitted", submitted != null && submitted);
        model.addAttribute("serviceTypes", List.of(
            "Home Pooja (General)", "Gruhapravesham (House Warming)",
            "Vivaha (Marriage Ceremony)", "Shashtipoorthi (60th Birthday)",
            "Sathabhishekam (80th Birthday)", "Naamkaran (Baby Naming)",
            "Upanayanam (Sacred Thread)", "Shraddham / Pitru Karma",
            "Vastu Shanti", "Satyanarayana Katha", "Sundara Kanda Parayanam",
            "Other (Specify in Comments)"
        ));
        model.addAttribute("nakshatrams", List.of(
            "Ashwini", "Bharani", "Krittika", "Rohini", "Mrigashira", "Ardra",
            "Punarvasu", "Pushya", "Ashlesha", "Magha", "Purva Phalguni", "Uttara Phalguni",
            "Hasta", "Chitra", "Swati", "Vishakha", "Anuradha", "Jyeshtha",
            "Moola", "Purva Ashadha", "Uttara Ashadha", "Shravana", "Dhanishtha",
            "Shatabhisha", "Purva Bhadrapada", "Uttara Bhadrapada", "Revati"
        ));
        return "priest";
    }

    @PostMapping("/request")
    public String request() {
        return "redirect:/priest?submitted=true";
    }
}
