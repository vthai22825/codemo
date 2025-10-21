package com.example.spring_security_demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/home")
    public String home() {
        return "trang này ai cũng vào được";
    }

    @GetMapping("/user")
    public String user() {
        return "trang user này thì admin và user đều xem đc";
    }

    @GetMapping("/admin")
    public String admin() {
        return "trang admin này thì chỉ có admin mới xem đc";
    }
}
