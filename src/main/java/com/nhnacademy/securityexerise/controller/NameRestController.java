package com.nhnacademy.securityexerise.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NameRestController {

    @RequestMapping("/rest-name")
    public String getName() {
        return "junseo";
    }
}
