package com.example.controller;

import com.example.entity.User;
import com.example.services.UserServices;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    public UserServices userServices;
    public UserController(UserServices userServices){
        this.userServices = userServices;
    }


    @PostMapping()
    public ResponseEntity<String> createUser(@RequestBody User user){
        userServices.createUser(user);

     return   ResponseEntity.status(HttpStatus.CREATED).body("UserCreated Successfully");
    }


    @PostMapping("/withProfile")
    public ResponseEntity<String> createUserWithProfile(@RequestBody User user , @RequestParam long profileId ,@RequestParam String bio ){
        userServices.createUserWithProfile(user , profileId , bio);


        return   ResponseEntity.status(HttpStatus.CREATED).body("UserCreated Successfully");
    }






}
