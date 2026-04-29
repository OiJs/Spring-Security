package com.nhnacademy.securityexerise.model;

import java.util.Arrays;
import java.util.Collection;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class AuthUser implements UserDetails {
    private final MemberEntity memberEntity;

    public AuthUser(MemberEntity memberEntity) {
        //TODO
        this.memberEntity = memberEntity;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        //TODO 변경
        return Arrays.asList(new SimpleGrantedAuthority("ROLE_" + memberEntity.getRole().toString().toUpperCase()));
    }

    @Override
    public String getPassword() {
        //TODO
        return memberEntity.getPassword();
    }

    @Override
    public String getUsername() {
        //TODO
        return memberEntity.getId();
    }

}