package com.nhnacademy.securityexerise.controller;

import com.nhnacademy.securityexerise.model.Member;
import com.nhnacademy.securityexerise.model.MemberLoginRequest;
import com.nhnacademy.securityexerise.service.MemberService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

//@Controller
//@RequestMapping("/login")
public class LoginController {
    private final MemberService memberService;
    public static final String LOGIN_USER = "LOGIN_USER";
    public LoginController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping
    public String loginPage() {
        return "login";
    }

    @PostMapping
    public ModelAndView processLogin(@ModelAttribute MemberLoginRequest loginRequest, HttpSession session)  {
        Member memberResponse = memberService.login(loginRequest);
        ModelAndView mav = new ModelAndView("home");
        mav.addObject("loginName", memberResponse.getName());
        HttpSession newSession = session;
        newSession.setAttribute(LOGIN_USER, memberResponse);
        return mav;
    }
}