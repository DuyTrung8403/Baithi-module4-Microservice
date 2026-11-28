### 1.Giải thích cơ chế Service Discovery: tại sao Gateway không gọi trực tiếp IP/Port?
    - Cơ chế: Khi các service khởi chạy, chúng tự đăng ký tên và địa chỉ của mình với Eureka Server. Khi Gateway cần gọi đến một service, nó sẽ hỏi Eureka Server để lấy thông tin về các instance của service đó (bao gồm IP và Port). Điều này giúp cho việc quản lý các service trở nên linh hoạt hơn, đặc biệt là khi các service có thể thay đổi địa chỉ IP hoặc port do scaling hoặc redeployment.
    - Lý do không gọi trực tiếp IP/Port: Nếu Gateway gọi trực tiếp IP/Port của service, nó sẽ gặp vấn đề khi service đó thay đổi địa chỉ (ví dụ khi service được scale up/down hoặc redeploy). Sử dụng Service Discovery giúp Gateway luôn có thông tin cập nhật về các instance của service, đảm bảo rằng các request luôn được gửi đến các instance đang hoạt động.
### 2. Nếu số lượng request tăng đột biến, làm thế nào để scale Customer Service mà không thay đổi cấu hình Gateway?
    - Chỉ cần chạy thêm nhiều bản san của 'customer-service' trên các máy chủ khác nhau. Eureka sẽ tự động cập nhật danh sách các instance của 'customer-service', và Gateway sẽ tự động nhận biết các instance mới mà không cần thay đổi cấu hình.
### 3. So sánh ưu/nhược điểm OpenFeign (Đồng bộ) vs Kafka (Bất đồng bộ) trong bài toán này?
    - OpenFeign (Đồng bộ):
        + Ưu điểm: Dễ triển khai, dễ debug, phù hợp với các yêu cầu cần phản hồi ngay lập tức.
        + Nhược điểm: Khi số lượng request tăng cao, có thể gây tắc nghẽn và giảm hiệu suất hệ thống.
    - Kafka (Bất đồng bộ):
        + Ưu điểm: Có khả năng xử lý lượng lớn request, không làm tắc nghẽn hệ thống, phù hợp với các yêu cầu không cần phản hồi ngay lập tức.
        + Nhược điểm: Phức tạp hơn trong triển khai và debug, cần quản lý message queue và consumer.