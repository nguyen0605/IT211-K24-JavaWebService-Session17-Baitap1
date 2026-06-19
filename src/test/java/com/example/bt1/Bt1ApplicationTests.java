package com.example.bt1;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.bt1.model.VerifiedTicketPayload;
import com.example.bt1.service.MovieTicketJwtService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;

@SpringBootTest
class Bt1ApplicationTests {

    @Autowired
    private MovieTicketJwtService movieTicketJwtService;

    @Test
    void shouldGenerateAndVerifyJwtSuccessfully() {
        String token = movieTicketJwtService.generateToken();
        VerifiedTicketPayload payload = movieTicketJwtService.verifyAndExtract(token);

        assertThat(payload.subject()).isEqualTo("user@movieticket.com");
        assertThat(payload.userId()).isEqualTo(123L);
        assertThat(payload.roles()).isEqualTo("USER");
    }
}
