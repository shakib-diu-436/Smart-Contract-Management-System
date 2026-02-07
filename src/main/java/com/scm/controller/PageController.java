package com.scm.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class PageController {
    @RequestMapping("/home")
    public String home(Model model) {
        System.out.println("Home Page Hendelar");
        model.addAttribute("name","Shakib Al Hassan");
        model.addAttribute("facebookPage","The Road Capped and Green Array");
        model.addAttribute("githubrepo","https://github.com/shakib-diu-436");
        return "home";
    }
}
