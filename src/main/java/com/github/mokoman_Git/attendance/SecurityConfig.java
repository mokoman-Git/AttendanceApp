package com.github.mokoman_Git.attendance;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
      // REST APIではCSRF保護をいったん無効化することが多いです
      .csrf(csrf -> csrf.disable())

      // エンドポイントごとのアクセス権限設定
      .authorizeHttpRequests(auth -> auth
          .requestMatchers("/html/public").permitAll() // /public/ で始まるパスは誰でもアクセスOK
          .requestMatchers("/public/public.html").permitAll() // /public/ で始まるパスは誰でもアクセスOK
          .requestMatchers("/html/user").authenticated()
          .requestMatchers("/html/admin").hasRole("ADMIN")
          .anyRequest().authenticated() // それ以外はすべて認証必須
      );

//      .httpBasic(Customizer.withDefaults()); // PostmanでテストしやすいようにBasic認証を有効化

    return http.build();
  }
}