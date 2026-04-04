package com.example.vietnam_ai_chat.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.vietnam_ai_chat.DTO.LoginRequest;
import com.example.vietnam_ai_chat.Service.LoginService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.vietnam_ai_chat.DTO.LoginResponse;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private LoginService loginService;

    //@requestbodyでJavascriptから来たリクエストをjavaオブジェクト(LoginRequestに変換)//
    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        String token = loginService.login(request);
        return new LoginResponse(token);
    }
    
}
