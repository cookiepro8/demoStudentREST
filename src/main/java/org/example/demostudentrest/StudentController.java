package org.example.demostudentrest;

import org.example.demostudentrest.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentService service;

    @RequestMapping("/students")
    public List<Student> getStudents(){return service.getStudents();}

    @PostMapping("/students")
    public void addStudent(@RequestBody Student student){
        service.addStudent(student);
    }



}
