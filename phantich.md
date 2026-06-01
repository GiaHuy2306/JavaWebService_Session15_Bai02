# Phân tích

### 1. Sự khác biệt giữa cơ chế bảo vệ CSRF dành cho ứng dụng web truyền thống (session-based) và ứng dụng REST API (stateless/token-based).

Web truyền thống
* Khi user đăng nhập -> Server tạo Session -> Session ID lưu trong Cookie -> Trình duyệt tự động gửi Cookie trong mọi request
* Do trình duyệt tự động gửi Cookie nên request có thể thực thi ngoài ý muốn => Sinh ra tấn công CSRF
* Để chống tấn công CSRF, server sẽ tạo token CSRF và lưu trong session, khi request đến server, server sẽ kiểm tra token CSRF trong request

Rest API (Stateless/ Token-Based)
* User login -> Server tạo token JWT -> Trình duyệt lưu token -> Trình duyệt chủ động gửi token trong header
* Không tự động gửi JWT
* Hacker không thể ép trình duyệt gửi Authrization Header
* Do đó nguy cơ CSRF gần như không tồn tại

### 2. Tại sao không nên vô hiệu hóa CSRF 1 cách mù quáng
* Có thể có nguy cơ bị hacker tấn công
* Sử dụng JESSIONID Cookie nếu vô hiệu hóa csrf
* Người dùng truy cập vào trang độc hại => trình duyet tự gửi JESSIONID hacker có thể tận dụng chuyền tiền thành công