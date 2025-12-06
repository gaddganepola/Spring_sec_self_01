package com.ddg.SpringSecSelf01.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Public {

    @GetMapping("/public")
    public String accessPublicUrl() {
        return "Public URL";
    }
}
