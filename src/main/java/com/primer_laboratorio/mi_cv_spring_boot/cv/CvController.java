package com.primer_laboratorio.mi_cv_spring_boot.cv;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CvController {

    @GetMapping("/curriculum")
    public String AboutMe(){
        return "curriculum";
    }
}
