package org.example.controller;

import org.example.model.GalleryAlbum;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/gallery")
public class GalleryController {

    @GetMapping({"", "/"})
    public String gallery(Model model) {
        model.addAttribute("pageTitle", "Media Gallery – SRRP Portal");
        model.addAttribute("albums", List.of(
            new GalleryAlbum("brahmotsavam-2025", "Brahmotsavam 2025", "✨", 48, "2025",
                List.of("🛕","🪔","🌸","👑","🎶","🙏","✨","🪅","🎊","🌺","📿","🔔")),
            new GalleryAlbum("rama-navami-2025", "Sri Rama Navami 2025", "🌸", 36, "2025",
                List.of("🌸","🙏","🪔","👑","🎶","📿","🌺","🔔","✨","🛕","🌼","🙌")),
            new GalleryAlbum("annadanam", "Annadanam Seva", "🍚", 24, "2025",
                List.of("🍚","🫕","🥘","🍲","🥗","🫙","🍽","🤲","🙏","❤","👨‍👩‍👧‍👦","🌿")),
            new GalleryAlbum("abhishekam", "Daily Abhishekam", "🪔", 20, "2026",
                List.of("🪔","💧","🌸","🌼","🏺","✨","🪷","🫧","🙏","👐","🌿","🔔")),
            new GalleryAlbum("veda-pathashala", "Veda Pathashala", "📚", 18, "2025",
                List.of("📚","✏","🎓","📖","🙏","🌟","👨‍🏫","👦","📿","🕉","🎶","✍")),
            new GalleryAlbum("festivals-2024", "Festivals 2024", "🎊", 60, "2024",
                List.of("🎊","🪅","🎶","🌸","✨","🛕","🪔","🌺","👑","🙏","🎉","🌼"))
        ));
        model.addAttribute("youtubeVideoIds", List.of(
            "LXb3EKWsInQ", "dQw4w9WgXcQ", "jNQXAC9IVRw"
        ));
        return "gallery";
    }
}
