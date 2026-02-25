package com.dansmultipro.TMS.controller;

import com.dansmultipro.TMS.dto.auth.LoginRequestDto;
import com.dansmultipro.TMS.dto.auth.LoginResponseDto;
import com.dansmultipro.TMS.service.UserService;
import com.dansmultipro.TMS.util.JwtUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@RestController
public class LoginController {
    private final AuthenticationManager authenticationManager;
    private final UserService userService;

    public LoginController(AuthenticationManager authenticationManager, UserService userService) {
        this.authenticationManager = authenticationManager;
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto requestDto) {
        var auth = new UsernamePasswordAuthenticationToken(requestDto.getEmail(), requestDto.getPassword());
        authenticationManager.authenticate(auth);
        var user = userService.findByEmail(requestDto.getEmail());

        var token = JwtUtil.generateToken(
                user.getId().toString(),
                Timestamp.valueOf(LocalDateTime.now().plusHours(2)));

        return new ResponseEntity<>(new LoginResponseDto(
                user.getFullName(), user.getRole().getCode(), token), HttpStatus.OK);
    }
}
