package com.nhnacademy.securityexerise.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

@Getter
public class MemberCreateCommand {
    private String name;
    private Integer age;
    @JsonProperty("class")
    private ClassType clazz;

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public void setClazz(ClassType clazz) {
        this.clazz = clazz;
    }
}