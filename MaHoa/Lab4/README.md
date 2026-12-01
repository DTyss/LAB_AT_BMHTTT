# Lab 4 - Trao đổi khóa Diffie–Hellman và TCP Socket

- Họ và tên: Nguyễn Thành Danh
- MSSV: 1150080046
- Lớp: 11THMT

## Môi trường
- Java Swing (NetBeans GUI Builder) + Maven; JDK 17
- Thư viện: Microsoft JDBC Driver (mssql-jdbc 12.8.1). Diffie–Hellman, DES, AES-GCM và Socket đều dùng gói có sẵn trong Java.
- Project `LAB4_DHSocket`, package `week_04`, lớp chính `week_04.frm_Menu`
- Microsoft SQL Server 2022 Express, instance SQLEXPRESS, TCP/IP cổng 14333, Mixed Mode
- Database `LAB4_DHSocket` (bảng `dbo.EventHistory`), tài khoản ứng dụng `lab4_user

## Nội dung
- Bài 4.1 — Diffie–Hellman (Alice, Bob, DESCS): Alice và Bob tạo cặp khóa DH 2048 bit (Bob dùng cùng p, g của Alice), trao đổi khóa công khai qua thư mục `data_lab4`, tự tính bí mật chung và so sánh vân tay SHA-256. Khóa DES 8 byte dẫn xuất từ bí mật chung; form DESCS mã hóa bằng khóa Alice và giải mã bằng khóa Bob để chứng minh hai khóa trùng nhau.
- Bài 4.2 — TCP Socket: Server và Client bắt tay Diffie–Hellman ngay trên kênh TCP, dẫn xuất khóa AES-256, rồi mọi thông điệp được mã hóa bằng AES-GCM. Có bản dòng lệnh (socket_Server/socket_Client) và bản giao diện (frm_socket_Server chạy ở luồng nền, frm_socket_Client).
- Tích hợp: frm_Menu, frm_KetNoiSQL, frm_LichSu; mỗi thao tác ghi một dòng vào `dbo.EventHistory` (tác nhân, thao tác, kết quả SUCCESS/FAIL) qua `PreparedStatement`.
