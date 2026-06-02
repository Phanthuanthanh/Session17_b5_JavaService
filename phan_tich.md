# Phân tích logic - Thiết kế bảo mật: Sân chơi tương tác Game Arcade

## 1. Chiến lược kết hợp phân quyền
Để đạt được mức độ bảo mật tối ưu và linh hoạt nhất, hệ thống sẽ kết hợp song hành cả hai phương pháp: **Phân quyền dựa trên URL (URL-based)** và **Phân quyền cấp phương thức (Method-level)**.

---

## 2. Ngữ cảnh áp dụng và Lý do lựa chọn

### Phân quyền dựa trên URL (`requestMatchers` trong SecurityConfig)
* **Ngữ cảnh áp dụng:** Áp dụng cho các nhóm API có cấu trúc đường dẫn phân tách tường minh theo vai trò như `/api/v1/admin/**` hoặc `/api/v1/moderator/**`.
* **Lý do:** Đóng vai trò như một lớp **"Tường lửa vòng ngoài"**. Hệ thống sẽ chặn đứng các request không hợp lệ ngay từ cổng vào của ứng dụng dựa trên cấu hình tập trung, giúp giảm tải tài nguyên xử lý cho server và tránh việc phải viết lặp đi lặp lại code kiểm tra quyền ở từng Controller.

### Phân quyền cấp phương thức (`@PreAuthorize` và `@Secured` tại Controller)
* **Ngữ cảnh áp dụng:** Áp dụng cho các API dùng chung endpoint hoặc các tác vụ yêu cầu kiểm tra điều kiện động phụ thuộc vào dữ liệu đầu vào (Ví dụ: `/api/v1/games/comments/{commentId}`).
* **Lý do:** Đóng vai trò như một lớp **"Bảo vệ vòng trong"**:
    * Dùng `@Secured` cho các phương thức kiểm tra vai trò tĩnh đơn giản (như yêu cầu thẳng quyền `ROLE_ADMIN`).
    * Dùng `@PreAuthorize` kết hợp ngôn ngữ biểu thức **SpEL** để xử lý các logic nghiệp vụ phức tạp và linh hoạt (Ví dụ: Người chơi thông thường `PLAYER` chỉ có quyền chỉnh sửa/xóa đối với chính bình luận do họ tạo ra, trong khi `ADMIN` và `MODERATOR` có quyền xóa mọi bình luận).