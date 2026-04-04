package com.example.vietnam_ai_chat.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class ViewContoller {
    @GetMapping("/login")
    public String loginpage() {
        return "login";
    }
    
}
