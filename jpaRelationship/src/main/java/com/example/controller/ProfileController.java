package com.example.controller;

import com.example.entity.Profile;
import com.example.entity.User;
import com.example.services.ProfileServices;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {


    public ProfileServices profileServices;
    public ProfileController (ProfileServices profileServices){
        this.profileServices= profileServices;
    }



    @PostMapping()
    public ResponseEntity<String> createProfile(@RequestBody Profile profile){
        profileServices.createProfile(profile);

        return   ResponseEntity.status(HttpStatus.CREATED).body("Profile Created Successfully");
    }


    @PostMapping("/withUser")
    public ResponseEntity<String> createProfileWithUser(@RequestBody Profile profile , @RequestParam long user_id ,@RequestParam String name ){
        profileServices.createProfilewithUser(profile , user_id , name);

        return   ResponseEntity.status(HttpStatus.CREATED).body("Profile Created Successfully");
    }




}
