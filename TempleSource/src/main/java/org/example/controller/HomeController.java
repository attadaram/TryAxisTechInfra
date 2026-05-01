package org.example.controller;

import org.example.model.Event;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("pageTitle", "SRRP Portal – Sri RajaRajeshwari Peetham, Sterling VA");
        model.addAttribute("youtubeEmbedId", "LXb3EKWsInQ");
        model.addAttribute("upcomingEvents", List.of(
            new Event(1, "Sri Rama Navami Mahotsav", "May 15, 2026", 15, "MAY", "2026",
                "Main Temple Hall", "Five-day grand celebration of Lord Rama's divine birth with special poojas and cultural programs.",
                "Festival", true, "🌸", "6:00 AM – 9:00 PM", true),
            new Event(2, "Veda Pathashala New Batch", "Jun 1, 2026", 1, "JUN", "2026",
                "Education Block", "Free enrollment for children aged 6–16. Learn Sanskrit and Vedic chanting.",
                "Education", true, "📚", "4:00 PM – 6:00 PM", true),
            new Event(3, "Yoga Divas Mahotsav", "Jun 21, 2026", 21, "JUN", "2026",
                "Temple Grounds", "International Yoga Day celebrations with free yoga sessions and meditation workshops.",
                "Wellness", true, "🧘", "6:00 AM – 8:00 AM", false)
        ));
        return "index";
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("pageTitle", "About Us – SRRP Portal");
        return "about";
    }
}
