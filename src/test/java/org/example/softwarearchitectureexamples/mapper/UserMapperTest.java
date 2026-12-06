package org.example.softwarearchitectureexamples.mapper;

import lombok.extern.slf4j.Slf4j;
import org.example.softwarearchitectureexamples.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Slf4j
class UserMapperTest {
    @Autowired
    private UserMapper userMapper;

    @Test
    public void save() {
        var user = User.builder()
                .account("1001")
                .password("1001")
                .role(User.USER)
                .name("BO")
                .build();
        userMapper.insertSelective(user);
    }

}