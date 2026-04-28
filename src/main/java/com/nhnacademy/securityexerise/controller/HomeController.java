package com.nhnacademy.securityexerise.controller;

import static com.nhnacademy.securityexerise.controller.LoginController.LOGIN_USER;

import com.nhnacademy.securityexerise.model.Member;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

//@Controller
public class HomeController {
    @GetMapping("/me")
    public ResponseEntity<Member> getMe(HttpSession session){
        Member member = (Member) session.getAttribute(LOGIN_USER);
        if (member == null){
            return ResponseEntity.status(401).build();
        }
        return ResponseEntity.ok(member);
    }
}
