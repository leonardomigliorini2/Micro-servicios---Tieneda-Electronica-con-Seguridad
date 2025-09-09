package com.MicroserviciosSecurity.security.Controller;


import com.MicroserviciosSecurity.security.Dto.AuthLoginRequestDto;
import com.MicroserviciosSecurity.security.Dto.AuthResponseDto;
import com.MicroserviciosSecurity.security.Service.UserDetailsServiceImp;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class ControllerLogin {
    @Autowired
    private UserDetailsServiceImp userDetailsServiceImp;
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(@RequestBody @Valid AuthLoginRequestDto userRequest){
       return new ResponseEntity<>(this.userDetailsServiceImp.loginUser(userRequest), HttpStatus.OK);
    }
}
