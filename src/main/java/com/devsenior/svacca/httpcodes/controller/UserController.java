package com.devsenior.svacca.httpcodes.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.svacca.httpcodes.dto.UserDto;
import com.devsenior.svacca.httpcodes.dto.UserRequest;
import com.devsenior.svacca.httpcodes.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserDto> getMethoName() {
        return userService.getAll();
    }

    @GetMapping("/{userName}")
    public UserDto getByUserName(@PathVariable String userName) {
        return userService.getByUserName(userName);
    }

    @GetMapping("/email")
    public UserDto getByemail(@RequestParam String email) {
        return userService.getByEmail(email);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public UserDto post(@Valid @RequestBody UserRequest user){
        return userService.create(user);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{userName}")
    public void delete(@PathVariable String userName){
        userService.delete(userName);
    }
}
