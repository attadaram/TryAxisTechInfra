package org.example.controller;

import org.example.model.Event;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Controller
public class EventsController {

    private static final List<Event> ALL_EVENTS = List.of(
        new Event(1, "Sri Rama Navami Mahotsav", "May 15–20, 2026", 15, "MAY", "2026",
            "Main Temple Hall, Sterling VA",
            "Five-day grand celebration marking the divine birth of Lord Sri Rama. Special abhishekams, cultural programs, Annadanam, and Harikatha discourse by renowned scholars.",
            "Festival", true, "🌸", "6:00 AM – 9:00 PM", true),
        new Event(2, "Hanuman Jayanti Celebrations", "May 23, 2026", 23, "MAY", "2026",
            "Temple Grounds",
            "Special poojas and Sundara Kanda Parayanam to celebrate the birthday of Lord Hanuman. Prasadam distribution for all devotees.",
            "Festival", true, "🙏", "5:30 AM – 8:00 PM", false),
        new Event(3, "Veda Pathashala – New Batch", "Jun 1, 2026", 1, "JUN", "2026",
            "Education Block, SRRP",
            "New batch of our free Veda Pathashala begins. Children aged 6–16 can learn Sanskrit, Vedic chanting, and traditional values from expert Gurus.",
            "Education", true, "📚", "4:00 PM – 6:00 PM", true),
        new Event(4, "Yoga Divas Mahotsav", "Jun 21, 2026", 21, "JUN", "2026",
            "Temple Grounds",
            "International Yoga Day celebrations with free yoga sessions, guided pranayama, and meditation workshops by certified instructors.",
            "Wellness", true, "🧘", "6:00 AM – 8:00 AM", false),
        new Event(5, "Ashadha Ekadashi Vishnu Puja", "Jul 6, 2026", 6, "JUL", "2026",
            "Main Sanctum Sanctorum",
            "Special Vishnu Sahasranama Archana and fasting observance on the auspicious Ashadha Ekadashi. Free Annadanam from noon.",
            "Pooja", true, "🪔", "5:30 AM – 8:30 PM", false),
        new Event(6, "Brahmotsavam 2026", "Aug 1–8, 2026", 1, "AUG", "2026",
            "SRRP Temple Complex",
            "The grandest festival of the year — eight days of elaborate rituals, processions, cultural programs, bhajans, and divine blessings for the entire community.",
            "Festival", true, "✨", "5:00 AM – 10:00 PM", true),
        new Event(7, "Bhagavad Gita Discourse Series", "Sep 5, 2026", 5, "SEP", "2026",
            "Temple Auditorium",
            "Monthly discourse on Bhagavad Gita by Swami Vidyananda. Free to attend. Suitable for all age groups seeking spiritual wisdom.",
            "Discourse", true, "📿", "5:00 PM – 7:00 PM", false),
        new Event(8, "Sri Krishna Janmashtami", "Aug 16, 2026", 16, "AUG", "2026",
            "Main Temple Hall",
            "Midnight celebration of Lord Krishna's birth with special abhishekam, bhajans, and cultural presentations by temple youth.",
            "Festival", true, "🎶", "8:00 PM – 12:30 AM", true)
    );

    @GetMapping("/events")
    public String events(@RequestParam(required = false) String category, Model model) {
        List<Event> events = category != null && !category.isEmpty()
            ? ALL_EVENTS.stream().filter(e -> e.category.equalsIgnoreCase(category)).collect(Collectors.toList())
            : ALL_EVENTS;
        model.addAttribute("pageTitle", "Events – SRRP Portal");
        model.addAttribute("events", events);
        model.addAttribute("filterCategory", category);
        model.addAttribute("categories", List.of("Festival", "Education", "Wellness", "Pooja", "Discourse"));
        return "events";
    }

    @GetMapping("/events/{id}")
    public String eventDetail(@PathVariable int id, Model model) {
        Event event = ALL_EVENTS.stream().filter(e -> e.id == id).findFirst()
            .orElse(ALL_EVENTS.get(0));
        model.addAttribute("pageTitle", event.title + " – SRRP Portal");
        model.addAttribute("event", event);
        model.addAttribute("relatedEvents",
            ALL_EVENTS.stream().filter(e -> e.id != id).limit(3).collect(Collectors.toList()));
        return "event-detail";
    }
}
