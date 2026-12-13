package com.example.services;

import com.example.entity.Profile;
import com.example.entity.User;
import com.example.repositery.ProfileRepository;
import com.example.repositery.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@Service
public class ProfileServices {

    public ProfileRepository profileRepository;
    public UserRepository userRepository;
    public ProfileServices(ProfileRepository profileRepository , UserRepository userRepository){
        this.profileRepository =profileRepository;
        this.userRepository = userRepository;
    }


    @Transactional
    public void createProfile(Profile profile) {
        profileRepository.save(profile);
    }




    @Transactional
    public void createProfilewithUser(Profile profile , long user_id , String name){

        profileRepository.save(profile);

        User user = new User();

        user.setId(user_id);
        user.setName(name);
        user.addProfile(profile);


        userRepository.save(user);


    }








}
