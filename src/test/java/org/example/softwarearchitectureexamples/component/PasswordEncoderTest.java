package org.example.softwarearchitectureexamples.component;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Slf4j
class PasswordEncoderTest {
    @Autowired
    private PasswordEncoder encoder;

    @Test
    public void test() {
        var str1 = "123456";
        var r1 = encoder.encode(str1);
        log.debug(r1);
        var r2 = encoder.encode(str1);
        log.debug(r2);
        var r3 = encoder.matches("123456", r1);
        log.debug("{}", r3);
        var x = "$2a$10$tcMWR0YhxRXDcI9C1JEnXe4h.JRih3LBwrjkW.309q1zqBUBc/oR6";
    }

}