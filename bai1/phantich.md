Nguyên nhân tài khoản user vẫn truy cập được /admin/orders là do cấu hình hiện tại chỉ kiểm tra đã đăng nhập hay chưa, chứ không kiểm tra vai trò (role).

Cấu hình hiện tại:

.authorizeHttpRequests(authorize -> authorize
.requestMatchers("/").permitAll()
.anyRequest().authenticated()
)

Ý nghĩa:
→ ai cũng truy cập được.
anyRequest().authenticated() → tất cả URL còn lại chỉ cần đăng nhập là được.

Khi người dùng user đăng nhập thành công:

/admin/orders không khớp với "/"
Spring Security sẽ áp dụng authenticated()
Vì user đã đăng nhập nên được phép truy cập

=> Hệ thống không có quy tắc nào yêu cầu /admin/** phải có role ADMIN, nên mọi tài khoản đã xác thực đều vào được trang quản trị.