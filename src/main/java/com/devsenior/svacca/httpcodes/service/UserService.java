package com.devsenior.svacca.httpcodes.service;

import java.util.List;

import com.devsenior.svacca.httpcodes.dto.UserDto;
import com.devsenior.svacca.httpcodes.dto.UserRequest;

public interface UserService {
    List<UserDto> getAll();

    UserDto getByUserName(String userName);

    UserDto getByEmail(String email);

    UserDto create(UserRequest user);

    void delete(String userName);
}
