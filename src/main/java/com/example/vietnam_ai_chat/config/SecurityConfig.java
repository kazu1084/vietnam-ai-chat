package com.example.vietnam_ai_chat.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    //SecurityFilterChainはリクエストをどうチェックするかのルール//
    //HttpSecurity→セキュリティ設定を書くためのオブジェクト//
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        //どのURLにアクセスするかを決める//
        //loginは誰でもアクセス可能にしている cssも表示できるようにする//
        http.
            authorizeHttpRequests(auth -> auth.requestMatchers("/login", "/css/**").permitAll()
            //ログイン以外の画面はログイン必須//
            .anyRequest().authenticated()
    )
    //ログインの仕組みを決める//
    .formLogin(form -> form
        //カスタムしたログインページを指定//
        .loginPage("/login")
        //ログインページは誰でも見れるように指定//
        .permitAll()
        )
        //ログアウト機能も誰でも使える//
        .logout(logout -> logout.permitAll());
      return http.build();
    }
    
    @Bean
    public PasswordEncoder PasswordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
