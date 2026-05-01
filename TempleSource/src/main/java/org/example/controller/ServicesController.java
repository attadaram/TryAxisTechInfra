package org.example.controller;

import org.example.model.ServiceItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/services")
public class ServicesController {

    private static final Map<String, List<ServiceItem>> SERVICES_BY_DEITY = new LinkedHashMap<>() {{
        put("Sri Rama & Sita Devi", List.of(
            new ServiceItem("rama-abhishekam", "Sri Rama", "Sri Rama Abhishekam",
                "Sacred bathing ceremony with milk, honey, and water. Invokes divine blessings.", 116, "45 min", "🪔", "Daily"),
            new ServiceItem("rama-archana", "Sri Rama", "Ashtothara Archana",
                "Offering of 108 names with flowers to Lord Sri Rama on your behalf.", 51, "20 min", "🌸", "Daily"),
            new ServiceItem("rama-sahasranamam", "Sri Rama", "Sahasranama Archana",
                "Chanting of 1008 names with flower offering — a deeply auspicious service.", 116, "60 min", "📿", "Weekly"),
            new ServiceItem("rama-kalyanam", "Sri Rama", "Sri Rama Kalyanam",
                "Divine wedding ceremony of Sri Rama and Sita Devi. Auspicious for newly weds.", 501, "90 min", "👑", "Special")
        ));
        put("Lord Ganesha", List.of(
            new ServiceItem("ganesha-abhishekam", "Lord Ganesha", "Ganesha Abhishekam",
                "Remove obstacles with the sacred bath of Lord Ganesha on Fridays.", 116, "45 min", "🐘", "Friday"),
            new ServiceItem("ganesha-archana", "Lord Ganesha", "Ganesha Ashtotharam",
                "108-name archana to Vighnarajeshwara for success and new beginnings.", 51, "20 min", "🌺", "Daily"),
            new ServiceItem("ganapathi-homam", "Lord Ganesha", "Ganapathi Homam",
                "Sacred fire ritual invoking Ganesha's blessings for removing all obstacles.", 1001, "2 hrs", "🔥", "Special")
        ));
        put("Lord Hanuman", List.of(
            new ServiceItem("hanuman-archana", "Lord Hanuman", "Hanuman Archana",
                "Devotional offering with chanting of 108 names on Tuesdays and Saturdays.", 51, "20 min", "🙏", "Tue/Sat"),
            new ServiceItem("hanuman-abhishekam", "Lord Hanuman", "Hanuman Abhishekam",
                "Special abhishekam on Saturdays with sesame oil and turmeric.", 116, "45 min", "💪", "Saturday"),
            new ServiceItem("sundara-kanda", "Lord Hanuman", "Sundara Kanda Parayanam",
                "Complete recitation of Sundara Kanda from Valmiki Ramayana.", 251, "3 hrs", "📖", "Special")
        ));
        put("Goddess Lakshmi", List.of(
            new ServiceItem("lakshmi-archana", "Goddess Lakshmi", "Lakshmi Ashtotharam",
                "108-name floral offering to Goddess Lakshmi for prosperity and abundance.", 51, "20 min", "🪷", "Friday"),
            new ServiceItem("lakshmi-homam", "Goddess Lakshmi", "Lakshmi Kubera Homam",
                "Sacred fire ritual invoking prosperity. Ideal for business growth.", 1501, "2.5 hrs", "🔥", "Special"),
            new ServiceItem("varalakshmi", "Goddess Lakshmi", "Varalakshmi Vratham",
                "Special puja observed on the Friday before Shravan Pournami.", 301, "90 min", "✨", "Annual")
        ));
    }};

    @GetMapping({"", "/"})
    public String services(Model model) {
        model.addAttribute("pageTitle", "Deities & Seva – SRRP Portal");
        model.addAttribute("servicesByDeity", SERVICES_BY_DEITY);
        return "services";
    }

    @GetMapping("/cart")
    public String cart(Model model) {
        model.addAttribute("pageTitle", "Service Cart – SRRP Portal");
        return "services-cart";
    }
}
