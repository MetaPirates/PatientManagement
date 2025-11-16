package com.example.AuthService.AuthCon;

import com.example.AuthService.DTO.LoginReqDTO;
import com.example.AuthService.DTO.LoginResDTO;
import com.example.AuthService.Services.AuthService;
import com.example.AuthService.Services.JWTUtil;
import io.jsonwebtoken.Jwt;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class Controller {

    private final AuthService authService;

    public Controller(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResDTO> loginReq(@RequestBody LoginReqDTO loginReqDTO) {
        if (authService.authenticate(loginReqDTO)) {
            LoginResDTO resDTO = new LoginResDTO(authService.generateToken(loginReqDTO));
            String token = resDTO.getToken();
            return ResponseEntity.ok().header("Authorization", token).body(resDTO);

        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

    @PostMapping("/validate")
    public ResponseEntity validateToken(@RequestHeader("Authorization") String token) {


       return authService.validate(token);

    }

}

