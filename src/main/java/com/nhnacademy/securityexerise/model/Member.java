package com.nhnacademy.securityexerise.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import tools.jackson.databind.annotation.JsonSerialize;
import tools.jackson.databind.ser.std.ToStringSerializer;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Member {
    private String name;
    @JsonSerialize(using = ToStringSerializer.class)
    private int age;
    @JsonSerialize(using = ToStringSerializer.class)
    @JsonProperty("class")
    private ClassType clazz;

    public Member (MemberEntity entity) {
                this.name = entity.getName();
                this.age = entity.getAge();
                this. clazz = entity.getClazz();
    }
}
