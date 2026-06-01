package project.bai1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminController {
    @GetMapping("/")
    public String home() {
        return "Welcome to the home page!";
    }
    @GetMapping("/public/products")
    public String publicProducts() {
        return "This is the public products page.";
    }
    @GetMapping("/admin/orders")
    public String adminOrders() {
        return "This is the admin orders page.";
    }
    @GetMapping("/user/profile")
    public String userProfile() {
        return "This is the user profile page.";
    }
}
