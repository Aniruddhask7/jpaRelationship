package com.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

@Entity
@Table(name = "users_info")
public class User {

    @Id
    private  long id;

    private String name;



    @OneToOne (mappedBy = "user")
    private Profile profile;

    public void addProfile(Profile profile){
        this.profile = profile;

        if(profile != null)profile.setUser(this);
    }

}
