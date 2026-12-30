package org.learn.counter.controllers;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @file MainController.java
 * @description Tracks each visitor's home page visits in the session and serves the Reading Archive.
 */
@Controller
public class MainController {

    private static final String VISITS_KEY = "visitDates";

    /**
     * Records one visit and shows the front desk.
     * @param session The current visitor's session.
     * @return The front desk view.
     */
    @GetMapping("/")
    public String index(HttpSession session) {
//        Integer count = (Integer) session.getAttribute("visitCount");
//
//        if (count == null) {
//            count = 1;  // First visit: what should the count become?
//        } else {
//            count++;    // Returning visit: how do you update it?
//        }
//        session.setAttribute("visitCount", count);
        addVisits(session, 1);
        return "index.jsp";
    }

    /**
     * Shows the archive without changing the count.
     * @param session The current visitor's session.
     * @param model   The data passed to the view.
     * @return The archive view.
     */
    @GetMapping("/counter")
    public String displayCount(HttpSession session, Model model) {
//        Integer count = (Integer) session.getAttribute("visitCount");
//        if (count == null) count = 0;
//        model.addAttribute("count", count);
        List<Date> visits = getVisits(session);
        model.addAttribute("visits", visits);
        model.addAttribute("count", visits.size());
        return "counter.jsp";
    }

    /**
     * Adds two visits and returns to the archive.
     * @param session The current visitor's session.
     * @return A redirect to the archive.
     */
    @PostMapping("/double")
    public String addTwo(HttpSession session) {
        addVisits(session, 2);
        return "redirect:/counter";
    }

    /**
     * Clears the visit log and returns to the archive.
     * @param session The current visitor's session.
     * @return A redirect to the archive.
     */
    @PostMapping("/reset")
    public String reset(HttpSession session) {
        session.removeAttribute(VISITS_KEY);
        return "redirect:/counter";
    }

    /**
     * Reads the visit log, which is empty for a new visitor.
     * @param session The current visitor's session.
     * @return The dates of the recorded visits.
     */
    private List<Date> getVisits(HttpSession session) {
        List<Date> visits = (List<Date>) session.getAttribute(VISITS_KEY);
        return visits == null ? new ArrayList<>() : visits;
    }

    /**
     * Stamps the log with the current date and saves it.
     * @param session The current visitor's session.
     * @param amount  The number of visits to add.
     */
    private void addVisits(HttpSession session, int amount) {
        List<Date> visits = getVisits(session);

        for (int i = 0; i < amount; i++) {
            visits.add(new Date());
        }

        session.setAttribute(VISITS_KEY, visits);
    }
}
