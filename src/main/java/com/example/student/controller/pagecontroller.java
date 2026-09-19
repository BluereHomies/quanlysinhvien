package com.example.student.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class pagecontroller {

    @GetMapping({"/", "/students"})
    public String students() {
        return "students";
    }
}