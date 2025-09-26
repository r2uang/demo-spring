package org.example.demo.service;

import lombok.AllArgsConstructor;
import org.example.demo.domain.Student;
import org.example.demo.dto.request.StudentRequest;
import org.example.demo.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    public Student createStudent(StudentRequest student) {
        Student oldStudent = studentRepository.findByCode(student.getStudentCode());
        if (oldStudent != null) {
            throw new RuntimeException("Code đã tồn tại");
        }

        Student newStudent = new Student();
        newStudent.setCode(student.getStudentCode());
        newStudent.setStudentName(student.getStudentName());
        newStudent.setAge(student.getStudentAge());
        return studentRepository.save(newStudent);
    }
}
