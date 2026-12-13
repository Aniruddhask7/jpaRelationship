package com.example.services;

import com.example.entity.Profile;
import com.example.entity.User;
import com.example.repositery.ProfileRepository;
import com.example.repositery.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class UserServices {

    public UserRepository userRepo;
    public ProfileRepository profileRepository;
    public UserServices(UserRepository userRepo ,ProfileRepository profileRepository){
        this.userRepo = userRepo;
        this.profileRepository = profileRepository;

    }


    @Transactional
    public void createUser(User user) {
        userRepo.save(user);
    }


    @Transactional
    public void createUserWithProfile(User user , long profileId  , String bio ){

        userRepo.save(user);

        Profile profile = new Profile();
        profile.setId(profileId);
        profile.setBio(bio);
        profile.addUser(user);

        profileRepository.save(profile);
    }




}
