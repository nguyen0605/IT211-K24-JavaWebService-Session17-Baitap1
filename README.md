# BT1 - JWT cơ bản cho hệ thống đặt vé rạp phim

## Cách làm

Project này giải quyết đúng 2 phần yêu cầu:

1. Phân tích lỗi logic: token bị ký bằng một `Secret Key` nhưng lúc xác minh lại dùng key khác, nên chữ ký không khớp và JWT bị báo không hợp lệ.
2. Thực thi: dùng đúng cùng một key cho cả bước ký và bước xác minh, sau đó in ra `subject`, `userId`, `roles`.

## Cấu trúc phân tầng

- `MovieTicketJwtUseCase`: điều phối luồng chạy demo.
- `service/MovieTicketJwtService`: tạo token, xác minh token, phân tích lỗi.
- `model/VerifiedTicketPayload`: mô hình dữ liệu sau khi giải mã.

## Chạy project

```bash
gradlew.bat bootRun
```

Kết quả console sẽ hiển thị phân tích lỗi và thông tin payload đã được xác minh.
