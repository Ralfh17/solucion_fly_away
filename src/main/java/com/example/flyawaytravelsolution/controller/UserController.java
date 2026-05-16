package com.example.flyawaytravelsolution.controller;

import com.example.flyawaytravelsolution.dto.request.RequestUserDto;
import com.example.flyawaytravelsolution.dto.response.ResponseIdDto;
import com.example.flyawaytravelsolution.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<ResponseIdDto> registerUser(@Valid @RequestBody RequestUserDto request) {
        ResponseIdDto response = userService.registerUser(request);
        return ResponseEntity.ok(response);
    }
}