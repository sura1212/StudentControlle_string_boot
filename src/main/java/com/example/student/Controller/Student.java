package com.example.student.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class Student {
    @GetMapping("/studentid/{id}")
    public int StudentId(@PathVariable int id){
        return id;

    }
    @GetMapping("/info")
    public  String info(){
        return "student details";
    }
    @GetMapping("/name")
    public String name(){
        return "pranay";

    }
    @GetMapping 
    public  String dep(){
        return "cse";
    }

    
}
