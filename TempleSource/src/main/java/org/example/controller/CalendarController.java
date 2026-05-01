package org.example.controller;

import org.example.model.CalendarEvent;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.time.Month;
import java.time.YearMonth;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Controller
@RequestMapping("/calendar")
public class CalendarController {

    private List<CalendarEvent> getEventsForMonth(int year, int month) {
        List<CalendarEvent> events = new ArrayList<>();
        if (year == 2026 && month == 5) {
            events.add(new CalendarEvent(1, "Harathi (Daily)", "abhishekam", "cal-abhishekam"));
            events.add(new CalendarEvent(6, "Apara Ekadashi", "festival", "cal-festival"));
            events.add(new CalendarEvent(10, "Navagraha Homam", "special", "cal-special"));
            events.add(new CalendarEvent(15, "Sri Rama Navami", "festival", "cal-festival"));
            events.add(new CalendarEvent(16, "Sri Rama Navami Day 2", "festival", "cal-festival"));
            events.add(new CalendarEvent(17, "Sri Rama Navami Day 3", "festival", "cal-festival"));
            events.add(new CalendarEvent(20, "Jyeshtha Ekadashi", "festival", "cal-festival"));
            events.add(new CalendarEvent(23, "Hanuman Jayanti", "festival", "cal-festival"));
            events.add(new CalendarEvent(25, "Pravachanam – Ramayana", "discourse", "cal-discourse"));
            events.add(new CalendarEvent(30, "Monthly Sahasranama Archana", "abhishekam", "cal-abhishekam"));
        } else if (year == 2026 && month == 6) {
            events.add(new CalendarEvent(1, "Veda Pathashala New Batch", "special", "cal-special"));
            events.add(new CalendarEvent(5, "Shashti Abhishekam", "abhishekam", "cal-abhishekam"));
            events.add(new CalendarEvent(6, "Ashadha Ekadashi Fast", "festival", "cal-festival"));
            events.add(new CalendarEvent(14, "Dakshinayana Punyakala", "festival", "cal-festival"));
            events.add(new CalendarEvent(21, "Yoga Divas Mahotsav", "special", "cal-special"));
            events.add(new CalendarEvent(22, "Pravachanam", "discourse", "cal-discourse"));
            events.add(new CalendarEvent(28, "Monthly Abhishekam", "abhishekam", "cal-abhishekam"));
        } else {
            events.add(new CalendarEvent(1, "Monthly Abhishekam", "abhishekam", "cal-abhishekam"));
            events.add(new CalendarEvent(11, "Ekadashi", "festival", "cal-festival"));
            events.add(new CalendarEvent(20, "Monthly Pravachanam", "discourse", "cal-discourse"));
            events.add(new CalendarEvent(25, "Sahasranama Archana", "abhishekam", "cal-abhishekam"));
        }
        return events;
    }

    private void populateModel(int year, int month, Model model) {
        YearMonth ym = YearMonth.of(year, month);
        LocalDate firstDay = ym.atDay(1);
        String monthName = Month.of(month).getDisplayName(TextStyle.FULL, Locale.ENGLISH);

        YearMonth prev = ym.minusMonths(1);
        YearMonth next = ym.plusMonths(1);

        model.addAttribute("pageTitle", monthName + " " + year + " – Temple Calendar – SRRP Portal");
        model.addAttribute("year", year);
        model.addAttribute("month", month);
        model.addAttribute("monthName", monthName);
        model.addAttribute("daysInMonth", ym.lengthOfMonth());
        model.addAttribute("firstDayOfWeek", firstDay.getDayOfWeek().getValue() % 7);
        model.addAttribute("calendarEvents", getEventsForMonth(year, month));
        model.addAttribute("prevYear", prev.getYear());
        model.addAttribute("prevMonth", prev.getMonthValue());
        model.addAttribute("nextYear", next.getYear());
        model.addAttribute("nextMonth", next.getMonthValue());
        model.addAttribute("todayDay", LocalDate.now().getDayOfMonth());
        model.addAttribute("isCurrentMonth",
            LocalDate.now().getYear() == year && LocalDate.now().getMonthValue() == month);
    }

    @GetMapping({"", "/"})
    public String calendar(Model model) {
        LocalDate now = LocalDate.now();
        populateModel(now.getYear(), now.getMonthValue(), model);
        return "calendar";
    }

    @GetMapping("/{year}/{month}")
    public String calendarMonth(@PathVariable int year, @PathVariable int month, Model model) {
        if (month < 1) { month = 1; } if (month > 12) { month = 12; }
        populateModel(year, month, model);
        return "calendar";
    }
}
