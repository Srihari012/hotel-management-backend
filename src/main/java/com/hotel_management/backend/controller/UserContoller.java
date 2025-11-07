package com.hotel_management.backend.controller;

import com.hotel_management.backend.dto.LoginRequest;
import com.hotel_management.backend.model.User;
import com.hotel_management.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hotel/user")
@CrossOrigin("*")
public class UserContoller {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user){
        try{
            return new ResponseEntity<>(userService.registerUser(user), HttpStatus.CREATED);
        }
        catch (DuplicateKeyException e){
            return new ResponseEntity<>("Username already exists. Please choose another one",HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest user){
        try{
            User loggedUser = userService.validateUserLogin(user.getUsername(),user.getPassword());
            return new ResponseEntity<>(loggedUser,HttpStatus.OK);
        }catch (RuntimeException e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.UNAUTHORIZED);
        }
    }
}
