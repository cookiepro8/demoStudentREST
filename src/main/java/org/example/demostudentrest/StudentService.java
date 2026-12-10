package org.example.demostudentrest;

import org.example.demostudentrest.model.Student;
import org.example.demostudentrest.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;


    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student student) {
//        student.setSId();Id(null);
        return studentRepository.save(student);
    }

    public List<Student> getStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(int id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("not found"));
    }

    public Student UpdateStudent(int id, Student updateDetails) {
        Student existing = getStudentById(id);
        existing.setSName(updateDetails.getSName());
        existing.setSId(updateDetails.getSId());
        existing.setMarks(updateDetails.getMarks());
        return studentRepository.save(existing);

    }


    public void deleteStudent(int id) {
        Student existing = getStudentById(id);
        studentRepository.delete(existing);
    }

}
