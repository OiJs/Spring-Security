package com.nhnacademy.securityexerise.controller;

import com.nhnacademy.securityexerise.model.ClassType;
import com.nhnacademy.securityexerise.model.Member;
import com.nhnacademy.securityexerise.model.MemberCreateCommand;
import com.nhnacademy.securityexerise.model.Requester;
import com.nhnacademy.securityexerise.service.SendService;
import com.nhnacademy.securityexerise.service.TelegramSenderService;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class MemberController {
    private final SendService sendService;
    final List<Member> members = new ArrayList<>();

    {
        members.add(new Member("신건영", 20, ClassType.A));
        members.add(new Member("김철수", 30, ClassType.B));
        members.add(new Member("이영희", 25, ClassType.C));
    }

    @GetMapping("/me")
    public Member getMember(Requester requester) {
        return new Member("lee junseo", 26, ClassType.A);
    }

    @PostMapping("/members")
    public ResponseEntity addMember(@RequestBody  MemberCreateCommand memberCreateCommand){
        // TODO
        Member member = new Member(memberCreateCommand.getName(), memberCreateCommand.getAge(), memberCreateCommand.getClazz());
        members.add(member);
        return ResponseEntity.status(HttpStatus.CREATED).body(member);
    }

    @GetMapping("/members")
    public List<Member> getMembers(Pageable pageable){
        System.out.println(pageable.getPageNumber());
        System.out.println(pageable.getPageSize());
        sendService.send("멤버 조회");
        return members;
    }
}
