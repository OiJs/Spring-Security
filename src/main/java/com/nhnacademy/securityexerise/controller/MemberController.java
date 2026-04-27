package com.nhnacademy.securityexerise.controller;

import com.nhnacademy.securityexerise.model.Member;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MemberController {
    @GetMapping("/me")
    public Member getMember() {
        return new Member("lee junseo", "26");
    }
}
