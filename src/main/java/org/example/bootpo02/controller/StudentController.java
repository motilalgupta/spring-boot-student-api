package org.example.bootpo02.controller;

import org.example.bootpo02.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @Autowired
    StudentService studentService;

    @GetMapping("/welcome")
    public String fetchDataFromDb(){
        return studentService.getStudentData();
    }
}
