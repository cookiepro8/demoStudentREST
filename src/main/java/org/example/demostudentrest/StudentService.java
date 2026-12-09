package org.example.demostudentrest;

import org.example.demostudentrest.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class StudentService {

    private final Student student;
    List<Student> Students = new ArrayList<>(Arrays.asList(
            new Student(101, "Abdul", 100)
    ));

    public StudentService(Student student) {
        this.student = student;
    }

    public List<Student> getStudents() {
        return Students;
    }

    public void addStudent(Student student) {
        Students.add(student);
    }
}
