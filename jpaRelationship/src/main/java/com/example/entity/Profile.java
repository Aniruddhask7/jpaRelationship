package com.example.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

@Entity
@Table(name = "profiles_info")
public class Profile {

    @Id
    private long id;

    private String bio;


    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;


    public void addUser(User user){
        this.user = user;
        if(user != null)user.setProfile(this);
    }




}
