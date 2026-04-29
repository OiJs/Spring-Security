package com.nhnacademy.securityexerise.model;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.user.OAuth2User;


public class AuthUser implements UserDetails, OAuth2User, Serializable {
    private final MemberEntity memberEntity;
    private Map<String, Object> attributes;

    public AuthUser(MemberEntity memberEntity) {
        this.memberEntity = memberEntity;
    }

    public AuthUser(OAuth2User oauthUser) {
        this.attributes = oauthUser.getAttributes();

        String email = oauthUser.getAttribute("email");

        MemberEntity tempMember = new MemberEntity();
        tempMember.setId(email);
        tempMember.setPassword("");
        tempMember.setRole(Role.GOOGLE);

        this.memberEntity = tempMember;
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

    @Override
    public Map<String, Object> getAttributes() {
        return attributes;
    }

    @Override
    public String getName() {
        return getAttribute("email");
    }
}