package com.nhnacademy.securityexerise.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class NameController {

    @ResponseBody
    @GetMapping("/name")
    public String getName() {
        return "junseo";
    }
}
