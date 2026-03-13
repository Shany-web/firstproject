package com.first.project.helloworld.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWoldController {

    @GetMapping("/greet")
    public String greetings(){
        return " hello world1111";
    }
    @GetMapping("/add")
    public int add(){
        return 20+20;

    }


}
