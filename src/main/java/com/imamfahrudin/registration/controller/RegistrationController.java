package com.imamfahrudin.registration.controller;

import com.imamfahrudin.registration.entity.User;
import com.imamfahrudin.registration.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/registration")
@RequiredArgsConstructor
@Slf4j
public class RegistrationController {

    private final UserService userService;

    @PostMapping("/register")
    public String register(@RequestBody User user) {
        log.info("Received registration request for email={}", user.getEmail());
        userService.registerUser(user);
        return "Registration in progress... Check console for event logs.";
    }
}
