package com.example.flyawaytravelsolution.auth;

import com.example.flyawaytravelsolution.dto.request.LoginDto;
import com.example.flyawaytravelsolution.dto.response.ResponseLoginDto;
import com.example.flyawaytravelsolution.security.JwtSecurity;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtSecurity jwtSecurity;

    public ResponseLoginDto login(LoginDto request) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        String token = jwtSecurity.generateToken(userDetails);

        return new ResponseLoginDto(token);
    }
}