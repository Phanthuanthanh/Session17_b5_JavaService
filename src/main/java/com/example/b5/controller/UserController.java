package com.example.b5.controller;

import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @GetMapping("/stats")
    @Secured("ROLE_ADMIN")
    public String getSystemStats() {
        return "Dữ liệu thống kê hệ thống dành riêng cho Admin.";
    }

    @PostMapping("/lock/{userId}")
    @Secured({"ROLE_MODERATOR", "ROLE_ADMIN"})
    public String lockUserAccount(@PathVariable Long userId) {
        return "Tài khoản người dùng " + userId + " đã bị khóa.";
    }
}