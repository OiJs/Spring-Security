package com.nhnacademy.securityexerise.controller;

import com.nhnacademy.securityexerise.model.ClassType;
import com.nhnacademy.securityexerise.model.Member;
import com.nhnacademy.securityexerise.model.MemberCreateCommand;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MemberController {
    @GetMapping("/me")
    public Member getMember() {
        return new Member("lee junseo", 26, ClassType.A);
    }

    @PostMapping("/members")
    public void getMember(@RequestBody MemberCreateCommand memberCreateCommand){
        System.out.println(memberCreateCommand);
    }
}
