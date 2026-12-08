# MaHoa Lab 5 - Hàm băm, Chứng chỉ số, BCrypt

- Họ và tên: Nguyễn Thành Danh
- MSSV: 1150080046
- Lớp: 11THMT
- Nội dung: MD5, SHA-1/256/512, kiểm tra toàn vẹn tệp, chứng chỉ X.509 (SHA256withRSA), băm mật khẩu BCrypt, lưu lịch sử trên SQL Server.

## Cấu trúc
- `LAB5_HamBam/` : project Maven (NetBeans), package `week_05`.
- `LAB5_HamBam/03_SQL_SERVER/` : script tạo CSDL và tài khoản.
- `HinhAnh_KetQua/` : ảnh kết quả chạy thật từng form.
- `11THMT-Lab5_1150080046-NguyenThanhDanh.docx` : báo cáo.

## Cách chạy
1. Chạy `03_SQL_SERVER/01_TAO_CSDL.sql` và `02_TAO_TAI_KHOAN.sql` trong SSMS (SQL Server cổng 14333).
2. Mở project bằng NetBeans (hoặc `mvn clean compile`), bấm Run Project để mở `frm_Menu`.
3. Vào form Kết nối SQL Server, nhập mật khẩu `LabUser@2026`, bấm Test Connection trước khi dùng các chức năng lưu lịch sử.

## Môi trường
JDK 17+, Maven, SQL Server Express (127.0.0.1:14333), thư viện BouncyCastle + jBCrypt + mssql-jdbc.
