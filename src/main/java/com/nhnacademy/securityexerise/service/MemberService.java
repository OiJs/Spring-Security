package com.nhnacademy.securityexerise.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nhnacademy.securityexerise.model.MemberLoginRequest;
import com.nhnacademy.securityexerise.model.Member;
import com.nhnacademy.securityexerise.model.MemberCreateCommand;
import com.nhnacademy.securityexerise.model.MemberEntity;
import com.nhnacademy.securityexerise.model.MemberUpdateCommand;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final RedisTemplate<String, Object> redisTemplate;
    private final ObjectMapper redisMapper;
    private final PasswordEncoder passwordEncoder;

    private String HASH_NAME = "Member";
    
    public void createMember(MemberCreateCommand memberCreateCommand) {
    //TODO
    /*
        1. MemberEntity 생성 (memberCreateCommand를 이용)
        2. redisTemplate를 이용하여 레디에서 저장. `Hash` 자료 구조를 사용 
    */
        Boolean isExists = redisTemplate.opsForHash().hasKey(HASH_NAME, memberCreateCommand.getId());

        if (Boolean.TRUE.equals(isExists)) {
            throw new IllegalStateException("이미 존재하는 아이디입니다: " + memberCreateCommand.getId());
        }
        String encodedPassword = passwordEncoder.encode(memberCreateCommand.getPassword());

        MemberEntity member = new MemberEntity(memberCreateCommand, encodedPassword);

        redisTemplate.opsForHash().put(HASH_NAME, member.getId(), member);

    //2개 차이?
//    Map<String, String> memberMap = new HashMap<>();
//    memberMap.put("id", entity.getId());
//    memberMap.put("name", entity.getName());
//    memberMap.put("age", String.valueOf(entity.getAge()));
//    memberMap.put("clazz", entity.getClazz().toString());
//    memberMap.put("role", entity.getRole().toString());
//    memberMap.put("password", entity.getPassword());
//
//    String redisKey = HASH_NAME +":"+ entity.getId();
//
//    redisTemplate.opsForHash().putAll(redisKey, memberMap);

    }

    public Member getMember(String id) {
        Object member = redisTemplate.opsForHash().get(HASH_NAME, id);

        MemberEntity entity = redisMapper.convertValue(member, MemberEntity.class);

            return new Member(entity);

    }

    public MemberEntity getMemberEntity(String id) {
        Object member = redisTemplate.opsForHash().get(HASH_NAME, id);

        return redisMapper.convertValue(member, MemberEntity.class);
    }


    public List<Member> getAllMembers() {
        List<Object> values = redisTemplate.opsForHash().values(HASH_NAME);

        return values.stream()
                .map(obj -> {
                    try {
                        MemberEntity entity = redisMapper.convertValue(obj, MemberEntity.class);
                        return new Member(entity.getId(), entity.getName(), entity.getAge(),
                                entity.getClazz(), entity.getRole(), entity.getPassword());
                    } catch (Exception e) {
                        return null;
                    }
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    public void deleteMember(String id) {
        Boolean isExists = redisTemplate.opsForHash().hasKey(HASH_NAME, id);

        if(!isExists.equals(Boolean.TRUE)) {
            throw new NoSuchElementException("존재하지 않는 id");
        }
        redisTemplate.opsForHash().delete(HASH_NAME, id);
    }

    public void updateMember(String id, MemberUpdateCommand command) {
        Object obj = redisTemplate.opsForHash().get(HASH_NAME, id);

        if (!(obj instanceof MemberEntity)) {
            throw new NoSuchElementException("수정할 멤버가 없습니다.");
        }
        MemberEntity entity = (MemberEntity) obj;
        command.updateEntity(entity);

        redisTemplate.opsForHash().put(HASH_NAME, id, entity);
    }

    public Member login(MemberLoginRequest request) {
        Object member = redisTemplate.opsForHash().get(HASH_NAME, request.getId());

        if (Objects.isNull(member)) {
            throw new NoSuchElementException("존재하지 않는 id입니다.");
        }

        MemberEntity entity = redisMapper.convertValue(member, MemberEntity.class);

        if (!entity.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("비밀번호가 일치하지 않습니다");
        }

        return new Member(entity);
    }
}