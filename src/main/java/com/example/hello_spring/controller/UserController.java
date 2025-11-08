package com.example.hello_spring.controller;

import com.example.hello_spring.dto.SimpleResponseDTO;
import com.example.hello_spring.dto.UserCreateDTO;
import com.example.hello_spring.dto.UserInputDTO;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/user")
public class UserController {

    @GetMapping("/validate")
    public ResponseEntity<SimpleResponseDTO> userData(
            @RequestParam String name,
            @RequestParam int age,
            @RequestParam String email
    ) {
        UserInputDTO user = new UserInputDTO(name, age, email);

        Boolean isValidEmail = user.getEmail().contains("@");
        Boolean isValidAge = user.getAge() >= 18 && user.getAge() <= 99;

        boolean success = isValidAge && isValidAge;
        String message = success ? "The data is valid" : "Invalid email or age";

        SimpleResponseDTO response = new SimpleResponseDTO(message, LocalDateTime.now(), success);

        if(success) {
            return ResponseEntity.ok().body(response); // Alternatives: ResponseEntity.ok(response); | ResponseEntity.status(HttpStatus.OK).body(response);
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build(); // 400
        }
    }

    @PostMapping("/create")
    public ResponseEntity<UserCreateDTO> createUser(@RequestBody @Valid UserCreateDTO user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }
}
