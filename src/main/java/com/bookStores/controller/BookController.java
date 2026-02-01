package com.bookStores.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class BookController {


    @GetMapping("/")
    public String homepage() {
        return "home";
    }

}
