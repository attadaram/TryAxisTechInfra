package org.example.controller;

import org.example.model.DarshanSlot;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/darshan")
public class DarshanController {

    @GetMapping({"", "/"})
    public String darshan(@RequestParam(required = false) Boolean booked, Model model) {
        model.addAttribute("pageTitle", "Darshan Booking – SRRP Portal");
        model.addAttribute("booked", booked != null && booked);
        model.addAttribute("morningSlots", List.of(
            new DarshanSlot("m1", "6:00 AM – 6:30 AM", 50, 42, "Morning"),
            new DarshanSlot("m2", "6:30 AM – 7:00 AM", 50, 38, "Morning"),
            new DarshanSlot("m3", "7:00 AM – 7:30 AM", 50, 29, "Morning"),
            new DarshanSlot("m4", "7:30 AM – 8:00 AM", 50, 15, "Morning"),
            new DarshanSlot("m5", "8:00 AM – 8:30 AM", 50, 8,  "Morning"),
            new DarshanSlot("m6", "8:30 AM – 9:00 AM", 50, 3,  "Morning"),
            new DarshanSlot("m7", "9:00 AM – 9:30 AM", 50, 0,  "Morning"),
            new DarshanSlot("m8", "9:30 AM – 10:00 AM", 50, 0, "Morning")
        ));
        model.addAttribute("eveningSlots", List.of(
            new DarshanSlot("e1", "4:00 PM – 4:30 PM", 50, 50, "Evening"),
            new DarshanSlot("e2", "4:30 PM – 5:00 PM", 50, 50, "Evening"),
            new DarshanSlot("e3", "5:00 PM – 5:30 PM", 50, 45, "Evening"),
            new DarshanSlot("e4", "5:30 PM – 6:00 PM", 50, 31, "Evening"),
            new DarshanSlot("e5", "6:00 PM – 6:30 PM", 50, 19, "Evening"),
            new DarshanSlot("e6", "6:30 PM – 7:00 PM", 50, 7,  "Evening"),
            new DarshanSlot("e7", "7:00 PM – 7:30 PM", 50, 2,  "Evening"),
            new DarshanSlot("e8", "7:30 PM – 8:00 PM", 50, 0,  "Evening")
        ));
        return "darshan";
    }

    @PostMapping("/book")
    public String book() {
        return "redirect:/darshan?booked=true";
    }
}
