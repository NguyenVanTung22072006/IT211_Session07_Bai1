# Phân tích vấn đề

Việc chèn thủ công logic đo thời gian bằng System.currentTimeMillis()
vào từng phương thức vi phạm nguyên tắc Separation of Concerns (SoC)
- Phân tách trách nhiệm.

Lý do:

- TransactionService chỉ nên xử lý nghiệp vụ giao dịch.
- Logic đo hiệu năng là chức năng phụ trợ (cross-cutting concern),
  không thuộc nghiệp vụ chính.

Hậu quả:

- Code bị lặp lại ở nhiều phương thức.
- Khó bảo trì.
- Khó mở rộng.
- Làm code rối (Code Tangling).

Giải pháp phù hợp:

Sử dụng Spring AOP với @Around Advice để tách riêng logic đo hiệu năng
ra khỏi business logic.