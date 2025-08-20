package com.excercises.java.best_of_the_year.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/")
public class RootController {
    
    @GetMapping("/")
    public String title(Model model,
    @RequestParam(name = "name") String name, @RequestParam("surname") String surname) {
        model.addAttribute("name", name);
        model.addAttribute("surname", surname);
        return "root";
    }

}
