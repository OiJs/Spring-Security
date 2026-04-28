package com.nhnacademy.securityexerise.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@AllArgsConstructor
@Setter
public class MemberLoginRequest {
    private String id;
    private String password;
}
