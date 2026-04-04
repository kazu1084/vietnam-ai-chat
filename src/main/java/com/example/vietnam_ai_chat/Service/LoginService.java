package com.example.vietnam_ai_chat.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.vietnam_ai_chat.Entity.User;
import com.example.vietnam_ai_chat.DTO.LoginRequest;
import com.example.vietnam_ai_chat.Repository.UserRepository;

@Service
public class LoginService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    //リクエストユーザーのアドレスを取ってきてそのアドレスがDB上に存在しないなら
    // エラーオブジェクトを生成する//
    public String login(LoginRequest request){
        User user = userRepository.findByEmail(request.getEmail())
                    .orElseThrow(()->new RuntimeException("ユーザーが存在しません"));

                    //リクエストのパスワードとそのDBに保存されているパスワードを比較//
                    //間違っていたらエラーオブジェクトを生成//
        if(!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())){
            throw new RuntimeException("パスワードが間違っています");
        }
        return "dummy-jwt-token";
        //このトークンはダミー,
        //実際はJWTやセッションIDを返す//
    }
}
