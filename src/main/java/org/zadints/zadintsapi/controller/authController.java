package org.zadints.zadintsapi.controller;

import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.zadints.zadintsapi.dto.user.request.RegisterUserRequest;

@Controller
@RequestMapping("/zadints/auth")
public class authController {
    @PostMapping(value = "/register", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Void> createUser(@Valid @RequestBody RegisterUserRequest userInput){

    }
}
