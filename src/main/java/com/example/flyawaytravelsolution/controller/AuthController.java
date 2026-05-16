package com.example.flyawaytravelsolution.controller;

import com.example.flyawaytravelsolution.auth.AuthService;
import com.example.flyawaytravelsolution.dto.request.LoginDto;
import com.example.flyawaytravelsolution.dto.response.ResponseLoginDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ResponseLoginDto> login(@RequestBody LoginDto request) {
        ResponseLoginDto response = authService.login(request);
        return ResponseEntity.ok(response);
    }
}