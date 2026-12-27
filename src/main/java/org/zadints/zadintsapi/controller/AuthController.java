package org.zadints.zadintsapi.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.zadints.zadintsapi.dto.user.request.LoginUserDtoRequest;
import org.zadints.zadintsapi.dto.user.response.AuthResponse;
import org.zadints.zadintsapi.service.UserDetailServiceImpl;

@Controller
@RequestMapping("/zadints/auth")
public class AuthController {

    UserDetailServiceImpl userDetailService;

    @PostMapping(value = "/register", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<AuthResponse> login(@RequestBody @Valid LoginUserDtoRequest userRequest){
        return new ResponseEntity<>(userDetailService.loginUser(userRequest), HttpStatus.OK);

    }
}
