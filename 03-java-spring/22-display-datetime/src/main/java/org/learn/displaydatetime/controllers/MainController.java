package org.learn.displaydatetime.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Date;

/**
 * @file MainController.java
 * @description Serves the dashboard, date, and time pages, passing the current
 * date to the views so the templates can format it with JSTL.
 */
@Controller
public class MainController {

    /**
     * Renders the dashboard with links to the date and time pages.
     * @return the index view name
     */
    @GetMapping("/")
    public String index() {
        return "index.jsp";
    }

    /**
     * Adds the current date to the model for the date page.
     * @param model the model that carries data to the view
     * @return the date view name
     */
    @GetMapping("/date")
    public String displayDate(Model model) {
        model.addAttribute("currentDate", new Date());
        return "date.jsp";
    }

    /**
     * Adds the current time to the model for the time page.
     * @param model the model that carries data to the view
     * @return the time view name
     */
    @GetMapping("/time")
    public String displayTime(Model model) {
        model.addAttribute("currentTime", new Date());
        return "time.jsp";
    }
}