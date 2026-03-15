package com.devsenior.svacca.httpcodes.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.devsenior.svacca.httpcodes.dto.UserDto;
import com.devsenior.svacca.httpcodes.dto.UserRequest;
import com.devsenior.svacca.httpcodes.exception.AlreadyExistException;
import com.devsenior.svacca.httpcodes.exception.MissingValuesException;
import com.devsenior.svacca.httpcodes.exception.UserNotFoundException;

@Service
public class MemoryUserService implements UserService{

    List<UserDto> list = new ArrayList<>();
    @Override
    public List<UserDto> getAll() {
        return list;
    }

    @Override
    public UserDto getByUserName(String userName) {
        return list.stream()
        .filter(u -> u.getUserName().equals(userName))
        .findFirst()
        .orElseThrow(() -> new UserNotFoundException());
    }

    @Override
    public UserDto getByEmail(String email) {
        return list.stream()
        .filter(u -> u.getEmail().equals(email))
        .findFirst()
        .orElseThrow(() -> new UserNotFoundException("No fue encontrado ningún usuario con el email proporcionado"));
    }

    @Override
    public UserDto create(UserRequest user) {

        if(user.getUserName() == null || user.getUserName().isBlank())
            throw new MissingValuesException("El nombre de usuario no fue proporcionado");

        //validar que el username no existe
        try {
            getByUserName(user.getUserName());
            throw new AlreadyExistException("Ya existe un usuario con el username dado");

        } catch (UserNotFoundException e) {

        }

        //validar que el email no existe

        if(user.getEmail() == null || user.getEmail().isBlank())
            throw new MissingValuesException("El email no fue proporcionado");

        try {
            getByEmail(user.getEmail());
            throw new AlreadyExistException("Ya existe un usuario con el email dado");
        } catch (UserNotFoundException e) {

        }
        var newUser = new UserDto();

        newUser.setName(user.getName());
        newUser.setEmail(user.getEmail());
        newUser.setUserName(user.getUserName());
        newUser.setPassword(user.getPassword());

        newUser.setHireData(LocalDate.now());
        newUser.setActive(true);
        System.out.println(newUser);
        list.add(newUser);
        return newUser;
    }

    @Override
    public void delete(String userName) {
        var existing = getByUserName(userName);
        list.remove(existing);
    }
    
}
