Dùng Parameterized {} lại tối ưu hiệu năng hơn dùng dấu +. Tại vì
    - Tránh khởi tạo chuỗi không cần thiết: Khi dùng dấu +, chuỗi mới sẽ được tạo ra 
ngay lập tức dù mức log đó có đang được bật hay không
    - Tiết kiệm bộ nhớ và tài nguyên: Giảm thiểu việc cấp phát bộ nhớ cho các chuỗi 
trung gian không dùng đến, giúp ứng dụng chạy mượt mà hơn
    - Code ngắn gọn, dễ đọc và dễ bảo trì hơn.