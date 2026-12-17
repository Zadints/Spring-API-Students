package org.zadints.zadintsapi.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/zadints")
public class UserController {
    @GetMapping("/users/me")
    public ResponseEntity<>
}
