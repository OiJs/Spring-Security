package com.nhnacademy.securityexerise.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MemberUpdateCommand {

    private String name;
    
    private int age;

    @JsonProperty("class")
    private ClassType clazz;
    
    private Role role;
    
    private String password;

    public void updateEntity(MemberEntity entity) {
        entity.setName(this.name);
        entity.setAge(this.age);
        entity.setClazz(this.clazz);
        entity.setRole(this.role);
        entity.setPassword(this.password);
    }
}