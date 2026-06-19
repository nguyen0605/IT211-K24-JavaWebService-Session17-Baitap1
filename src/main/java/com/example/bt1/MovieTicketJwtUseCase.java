package com.example.bt1;

import com.example.bt1.model.VerifiedTicketPayload;
import com.example.bt1.service.MovieTicketJwtService;
import org.springframework.stereotype.Component;

@Component
public class MovieTicketJwtUseCase {

    private final MovieTicketJwtService movieTicketJwtService;

    public MovieTicketJwtUseCase(MovieTicketJwtService movieTicketJwtService) {
        this.movieTicketJwtService = movieTicketJwtService;
    }

    public void runDemo() {
        System.out.println("=== BT1 - Hệ thống đặt vé rạp phim ===");
        System.out.println("Phân tích lỗi:");
        System.out.println(movieTicketJwtService.explainFailureReason());

        String token = movieTicketJwtService.generateToken();
        System.out.println("JWT đã tạo: " + token);

        VerifiedTicketPayload payload = movieTicketJwtService.verifyAndExtract(token);
        System.out.println("JWT hợp lệ và đã xác minh thành công.");
        System.out.println("Subject: " + payload.subject());
        System.out.println("User ID: " + payload.userId());
        System.out.println("Roles: " + payload.roles());
    }
}
