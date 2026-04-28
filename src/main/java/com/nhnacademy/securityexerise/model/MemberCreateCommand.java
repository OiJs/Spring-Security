package com.nhnacademy.securityexerise.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

@Getter
public class MemberCreateCommand {
    private String id;
    @Getter
    private String name;
    @Getter
    private Integer age;
    @Getter
    @JsonProperty("class")
    private ClassType clazz;
    @Getter
    private Role role;
    private String password;

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public void setClazz(ClassType clazz) {
        this.clazz = clazz;
    }

    public Member createMember() {
        Member newMember = new Member(
                this.getId(),
                this.getName(),
                this.getAge(),
                this.getClazz(),
                this.getRole(),
                this.getPassword()
        );
        return newMember;
    }
}