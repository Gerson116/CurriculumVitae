package com.primer_laboratorio.mi_cv_spring_boot.models;


import lombok.*;

@Getter
@Setter
public class User {
    private String name;
    private String lastName;
    private String phone;

    public User(String name, String lastName, String phone){
        this.name = name;
        this.lastName = lastName;
        this.phone = phone;
    }
}
