package org.example.controller;

import org.example.model.PoojaCategory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

@Controller
@RequestMapping("/pooja")
public class PoojaController {

    private static final Map<String, List<PoojaCategory>> POOJA_BY_TYPE = new LinkedHashMap<>() {{
        put("Homam", List.of(
            new PoojaCategory("ganapathi-homam", "Homam", "Ganapathi Homam",
                "Sacred fire ritual to Lord Ganesha for removing obstacles and ensuring auspicious beginnings.",
                1001, "2 hrs", 1, "🔥", List.of("Ganapathi Pooja", "Homam with 108 Ahutis", "Prasadam Distribution")),
            new PoojaCategory("navagraha-homam", "Homam", "Navagraha Homam",
                "Propitiation of all nine planetary deities to bring harmony and positive energy.",
                2001, "3 hrs", 2, "🌟", List.of("9 Individual Poojas", "Navagraha Homam", "Prasadam")),
            new PoojaCategory("sudarshana-homam", "Homam", "Sudarshana Homam",
                "Powerful fire ritual invoking Lord Sudarshana for protection and removal of evil.",
                3001, "4 hrs", 2, "⚡", List.of("Sudarshana Pooja", "1008 Ahutis", "Mangala Harathi", "Prasadam")),
            new PoojaCategory("ayushya-homam", "Homam", "Ayushya Homam",
                "Performed for longevity and good health, especially on birthdays and auspicious days.",
                1501, "2.5 hrs", 1, "🌿", List.of("Pooja", "Homam", "Aayushya Darshan", "Prasadam"))
        ));
        put("Abhishekam", List.of(
            new PoojaCategory("daily-abhishekam", "Abhishekam", "Daily Abhishekam",
                "The regular sacred bathing ceremony of the presiding deity every morning.",
                116, "45 min", 1, "🪔", List.of("Panchamruta Abhishekam", "Pushpa Alankaram", "Harathi")),
            new PoojaCategory("special-abhishekam", "Abhishekam", "Special Abhishekam",
                "Enhanced ceremony with 9 sacred substances (navadravya) on special occasions.",
                251, "90 min", 1, "✨", List.of("Navadravya Abhishekam", "Full Alankaram", "Archana", "Harathi")),
            new PoojaCategory("maha-abhishekam", "Abhishekam", "Maha Abhishekam",
                "Grand abhishekam ceremony with 108 kalashas. Typically performed on major festivals.",
                1001, "3 hrs", 3, "👑", List.of("108 Kalasha Abhishekam", "Grand Alankaram", "Sahasranama Archana", "Prasadam"))
        ));
        put("Archana", List.of(
            new PoojaCategory("ashtotharam", "Archana", "Ashtothara Archana (108)",
                "Chanting of 108 divine names while offering flowers. Auspicious for all occasions.",
                51, "20 min", 1, "🌸", List.of("108 Name Chanting", "Flower Offering", "Prasadam")),
            new PoojaCategory("sahasranamam", "Archana", "Sahasranama Archana (1008)",
                "Offering of 1008 names with individual flowers — deeply meritorious and spiritually uplifting.",
                116, "60 min", 1, "📿", List.of("1008 Name Chanting", "Individual Flower Offering", "Maha Harathi", "Prasadam")),
            new PoojaCategory("pushpa-archana", "Archana", "Pushpa Archana",
                "Simple and heartfelt floral offering accompanied by Vedic chanting.",
                31, "15 min", 1, "🌺", List.of("Flower Offering", "Brief Chanting", "Prasadam"))
        ));
    }};

    @GetMapping({"", "/"})
    public String pooja(@RequestParam(required = false) Boolean booked, Model model) {
        model.addAttribute("pageTitle", "Pooja Booking – SRRP Portal");
        model.addAttribute("poojaByType", POOJA_BY_TYPE);
        model.addAttribute("booked", booked != null && booked);
        return "pooja";
    }

    @PostMapping("/book")
    public String book() {
        return "redirect:/pooja?booked=true";
    }
}
