package com.portafolio.portafolio_backen.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {

    @GetMapping("/")
    public String showIndex() {
        System.out.println("Mostrando la pagina de inicio...");
        return "index";
    }

}
