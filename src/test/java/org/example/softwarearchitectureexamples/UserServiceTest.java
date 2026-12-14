package org.example.softwarearchitectureexamples;

import lombok.extern.slf4j.Slf4j;
import org.example.softwarearchitectureexamples.entity.User;
import org.example.softwarearchitectureexamples.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Slf4j
class UserServiceTest {
@Autowired
private UserService userService;
    @Test
    void addUser() {
        var user = User.builder()
                .account("1002")
                // 密码默认为账号，且编码
                //.password("1002")
                .role(User.USER)
                .name("SUN")
                .build();
        var u2  = userService.addUser(user);
        log.debug("{}", u2);
    }

    @Test
    void getUser() {
        var user = userService.getUser(60042316193856L);
        log.debug("{}", user);
    }

    @Test
    void listAddresses() {
        userService.listAddresses(60042316193856L)
                .forEach(IO::println);
    }
}