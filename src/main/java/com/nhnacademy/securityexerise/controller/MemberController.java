package com.nhnacademy.securityexerise.controller;

import static com.nhnacademy.securityexerise.controller.LoginController.LOGIN_USER;

import com.nhnacademy.securityexerise.model.ClassType;
import com.nhnacademy.securityexerise.model.Member;
import com.nhnacademy.securityexerise.model.MemberCreateCommand;
import com.nhnacademy.securityexerise.model.MemberUpdateCommand;
import com.nhnacademy.securityexerise.model.Requester;
import com.nhnacademy.securityexerise.service.MemberService;
import com.nhnacademy.securityexerise.service.SendService;
import com.nhnacademy.securityexerise.service.TelegramSenderService;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class MemberController {
    private final SendService sendService;
    private final MemberService memberService;

    @GetMapping("/me")
    public ResponseEntity<Member> getMe(HttpSession session){
        Member member = (Member) session.getAttribute(LOGIN_USER);
        if (member == null){
            return ResponseEntity.status(401).build();
        }
        return ResponseEntity.ok(member);
    }

    @PostMapping("/members")
    public ResponseEntity addMember(@RequestBody  MemberCreateCommand memberCreateCommand) {
        // TODO
        memberService.createMember(memberCreateCommand);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }


    @GetMapping("/members/{id}")
    public ResponseEntity<Member> getMember(@PathVariable String id) {
        return ResponseEntity.ok(memberService.getMember(id));
    }

    @GetMapping("/members")
    public ResponseEntity<List<Member>> getAllMembers() {
        return ResponseEntity.ok(memberService.getAllMembers());
    }

    @PutMapping("/members/{id}")
    public ResponseEntity<Void> updateMember(@PathVariable String id,
                                       @RequestBody MemberUpdateCommand memberUpdateCommand) {

        memberService.updateMember(id, memberUpdateCommand);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/members/{id}")
    public ResponseEntity<Void> deleteMember(@PathVariable String id) {
        memberService.deleteMember(id);
        return ResponseEntity.noContent().build();
    }
}
