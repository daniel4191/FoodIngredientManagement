package kr.swdl.foodingredientmanagement.service;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest
@Slf4j
public class PasswordEncoderTest {
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    void 비밀번호_인코딩() {

        String encodedPassword = passwordEncoder.encode("1234");

        log.info("암호화된 비밀번호: {}", encodedPassword);

        assertThat(passwordEncoder.matches("1234", encodedPassword))
                .isTrue();
    }
}
