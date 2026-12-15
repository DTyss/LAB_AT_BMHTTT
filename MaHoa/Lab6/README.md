# MaHoa Lab 6 - An toàn mạng và giám sát hệ thống

- Họ và tên: Nguyễn Thành Danh
- MSSV: 1150080046
- Lớp: 11THMT
- Link video: https://www.youtube.com/@ThanhDanhNguyen-zu7yp

## Nội dung
Dùng Python: tạo Web Server ba bậc (HTTP 200/404), đối chiếu IP và MAC của gateway (ARP + lệnh Windows), bắt gói TCP trên loopback, kiểm tra cổng OPEN/CLOSED, quan sát ICMP và sửa payload bản sao, giám sát hệ thống (CPU/RAM/ổ đĩa/log) kèm gửi thông báo Telegram hoặc nhánh ngoại tuyến. Bài mở rộng: giao diện Tkinter kiểm tra cổng.

## Cấu trúc
- `Lab06/` : mã nguồn Python, HTML và requirements.txt (giữ đúng cấu trúc thư mục).
- `HinhAnh_KetQua/` : ảnh kết quả chạy thật từng bài.
- `11THMT-Lab6_1150080046-NguyenThanhDanh.docx` : báo cáo.

## Cách chạy
1. Mở thư mục `Lab06` bằng VS Code. Tạo môi trường ảo: `py -3.12 -m venv .venv`, rồi `.\.venv\Scripts\python.exe -m pip install -r requirements.txt`.
2. Chọn trình thông dịch `.venv` trong VS Code.
3. Chạy từng tệp theo tài liệu. Bài 02, 03, 05 cần Npcap. Bài 06 có nhánh ngoại tuyến `monitor/monitor-bot-offline.py` nếu không dùng Telegram.

## Môi trường
Windows 11, Python 3.12.8, Npcap, VS Code. Thư viện: scapy, requests, psutil, python-telegram-bot.

## Ghi chú
- Bài 02 thực hiện trên mạng Wi-Fi riêng và các lệnh Windows (ipconfig, ping, arp -a) do không còn máy ảo.
- Không đưa `.venv`, `__pycache__`, `.pcap`, `.log` hoặc token/Chat ID vào repo.
