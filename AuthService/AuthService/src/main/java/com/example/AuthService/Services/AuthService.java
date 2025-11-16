package com.example.AuthService.Services;

import com.example.AuthService.DTO.LoginReqDTO;
import com.example.AuthService.Models.User;
import com.example.AuthService.Models.UserDetails;
import com.example.AuthService.Repo.AuthRepo;
//import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthRepo authRepo;
    //private final PasswordEncoder encoder;
    private final JWTUtil jwtUtil;

    public AuthService(AuthRepo authRepo, JWTUtil jwtUtil) {
        this.authRepo = authRepo;
       // this.encoder = encoder;
        this.jwtUtil = jwtUtil;
    }

    public boolean authenticate(LoginReqDTO reqDTO){
        User user = authRepo.findByEmail(reqDTO.getEmail());
        return user.getPassword().equals(reqDTO.getPassword())
        ? true
        : false;

    }

    public String generateToken(LoginReqDTO reqDTO){
        return jwtUtil.generateToken(reqDTO);
    }
    public ResponseEntity<String> validate(String token){
        try {
          String scope= jwtUtil.validatetoken(token);

            return ResponseEntity.status(HttpStatus.OK).body(scope);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }


}
