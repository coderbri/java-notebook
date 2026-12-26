package org.learn.fruityloops.controllers;

import org.learn.fruityloops.models.Item;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;

/**
 * @file ItemController.java
 * @description Serves the Fruit Store page and supplies its list of fruits.
 */
@Controller
public class ItemController {

    @GetMapping("/")
    public String index(Model model) {

        /**
         * Builds the list of fruits and passes it to the view.
         *
         * @param model the data shared with the JSP
         * @return the name of the view to render
         */
        ArrayList<Item> fruits = new ArrayList<>();
        fruits.add(new Item("Kiwi", 1.5));
        fruits.add(new Item("Mango", 2.0));
        fruits.add(new Item("Goji Berries", 4.0));
        fruits.add(new Item("Guava", .75));
        fruits.add(new Item("Apple", 1.50));
        fruits.add(new Item("Honeydew", 4.50));
        fruits.add(new Item("Watermelon", 6.0));

        model.addAttribute("fruits", fruits);

        return "index.jsp";
    }
}
