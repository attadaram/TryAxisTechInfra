package org.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/hundi")
public class HundiController {

    @GetMapping({"", "/"})
    public String hundi(@RequestParam(required = false) Boolean success, Model model) {
        model.addAttribute("pageTitle", "Hundi Donation – SRRP Portal");
        model.addAttribute("success", success != null && success);
        model.addAttribute("hundiTypes", List.of(
            "General Hundi (Sri Rama Sannadhi)",
            "Sri Hanuman Hundi",
            "Sri Ganesha Hundi",
            "Annadanam Hundi (Food Offering)",
            "Gopuram / Temple Construction",
            "Veda Pathashala (Education Fund)"
        ));
        return "hundi";
    }

    @PostMapping("/donate")
    public String donate() {
        return "redirect:/hundi?success=true";
    }
}
