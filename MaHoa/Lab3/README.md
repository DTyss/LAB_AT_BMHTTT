# Lab 3 - Mã hóa khóa công khai (RSA – ECC – RSA+AES – ECDSA – SQL Server)

- Họ và tên: Nguyễn Thành Danh
- MSSV: 1150080046
- Lớp: 11THMT

## Môi trường
- Java Swing (NetBeans GUI Builder) + Maven; JDK 17
- Thư viện: Microsoft JDBC Driver (mssql-jdbc 12.8.1). RSA, ECC, AES, ECDSA đều dùng `java.security` / `javax.crypto` có sẵn.
- Project `LAB3_MaHoaKhoaCongKhai`, package `week_03`, lớp chính `week_03.frm_Menu`
- Microsoft SQL Server 2022 Express, instance SQLEXPRESS, TCP/IP cổng 14333, Mixed Mode
- Database `LAB3_MaHoaKhoaCongKhai` (bảng `dbo.History`), tài khoản ứng dụng `lab3_user`

## Cấu trúc thư mục
- `LAB3_MaHoaKhoaCongKhai/` — mã nguồn Java NetBeans (pom.xml, các lớp `.java` và tệp giao diện `.form`)
  - `src/main/java/week_03/` — lớp dùng chung, 5 lớp thuật toán, lớp console RSADemo, bảy form
  - `03_SQL_SERVER/01_Tao_CSDL.sql` — tạo database và bảng `dbo.History`
  - `03_SQL_SERVER/03_KiemTra_LichSu.sql` — truy vấn lịch sử và thống kê
- `HinhAnh_KetQua/` — ảnh kết quả chạy thật của từng bài
- `11THMT-Lab3_1150080046-NguyenThanhDanh.docx` — báo cáo

## Nội dung
- Bài 3.1 — RSA (console `RSADemo`): tạo khóa 2048/3072 bit, mã hóa/giải mã `HELLO RSA` bằng OAEP-SHA256; giới hạn bản rõ 190 byte (2048) và 318 byte (3072).
- Bài 3.2 — RSA (Swing `frm_RSA`): mã hóa/giải mã; mã hóa cùng bản rõ hai lần cho hai bản mã khác nhau do OAEP có ngẫu nhiên.
- Bài 3.3 — ECC (`frm_ECC`): ECIES trên secp256r1 (ECDH + HKDF + AES-GCM), Save/Load Keys; giải mã bằng khóa sai thất bại.
- Bài 3.4 — Hệ mã lai RSA + AES (`frm_RSA_AES`): AES-256-GCM cho văn bản dài, RSA-OAEP bọc khóa AES; sửa bản mã làm giải mã thất bại.
- Bài 3.5 — Chữ ký số ECDSA (`frm_ECC_Signature`): ký/xác minh `THONG DIEP A` cho VALID; sửa thông điệp hoặc đổi khóa cho INVALID.
- Tích hợp: `frm_Menu`, `frm_KetNoiSQL`, `frm_LichSu`; ghi/đọc `dbo.History` (ENCRYPT/DECRYPT/SIGN/VERIFY) qua `PreparedStatement`.

## Kết quả kiểm thử (tự động)
- RSA-2048 bản mã 344 ký tự Base64, giới hạn 190 byte; RSA-3072 bản mã 512 ký tự, giới hạn 318 byte.
- ECC, RSA+AES giải mã đúng; dùng khóa sai hoặc sửa bản mã đều thất bại (AES-GCM phát hiện).
- ECDSA: đúng thông điệp + đúng khóa = VALID; sửa thông điệp hoặc đổi khóa = INVALID.

## Cách chạy
1. Mở `LAB3_MaHoaKhoaCongKhai` bằng NetBeans, Clean and Build (lần đầu Maven tải thư viện).
2. Trong SSMS chạy `01_Tao_CSDL.sql`, sau đó tạo tài khoản đăng nhập `lab3_user` trên máy cá nhân (kịch bản chứa mật khẩu nên không đưa lên kho mã).
3. Bài 3.1: nhấp phải `RSADemo.java` → Run File, nhập 2048 (và 3072) để so sánh.
4. Run Project (F6) mở menu chính; bấm Kết nối SQL Server rồi làm lần lượt các bài.

## Lưu ý bảo mật
- Không đăng mật khẩu hay khóa riêng thật lên GitHub: kịch bản tạo tài khoản SQL (chứa mật khẩu) giữ ngoài kho mã; các tệp khóa trong ảnh là khóa thử nghiệm.
- Bảng `dbo.History` chỉ lưu thuật toán, thao tác, độ dài dữ liệu và trạng thái thành công/thất bại, không lưu khóa hay bản rõ.
