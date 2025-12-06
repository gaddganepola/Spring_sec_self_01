package com.ddg.SpringSecSelf01.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class secured {

    @GetMapping("/secured")
    public String accessSecuredUrl() {
        return "Secured URL";
    }
}
