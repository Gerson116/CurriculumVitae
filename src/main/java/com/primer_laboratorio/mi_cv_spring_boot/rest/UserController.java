package com.primer_laboratorio.mi_cv_spring_boot.rest;

import com.primer_laboratorio.mi_cv_spring_boot.models.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UserController {
    @GetMapping("/user")
    public User getUser(){
        //....
        User objUser = new User("Gerson", "Santos", "8294493535");
        return objUser;
    }
}
