package com.example.demo.jws_session12_bai4.service;

import com.example.demo.jws_session12_bai4.exception.StudentNotFoundException;
import com.example.demo.jws_session12_bai4.model.Student;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class StudentService {

    private final Map<Long, Student> students = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    @PostConstruct
    public void seedData() {
        createStudent(new Student(null, "SV001", "Nguyen Van A", "Information Technology", 3.4));
        createStudent(new Student(null, "SV002", "Tran Thi B", "Software Engineering", 3.7));
    }

    public List<Student> getAllStudents() {
        return students.values()
                .stream()
                .sorted(Comparator.comparing(Student::getId))
                .toList();
    }

    public Student getStudentById(Long id) {
        Student student = students.get(id);
        if (student == null) {
            throw new StudentNotFoundException(id);
        }
        return student;
    }

    public Student createStudent(Student student) {
        Long id = nextId.getAndIncrement();
        Student createdStudent = new Student(
                id,
                student.getStudentCode(),
                student.getFullName(),
                student.getMajor(),
                student.getGpa()
        );
        students.put(id, createdStudent);
        return createdStudent;
    }

    public Student updateStudent(Long id, Student student) {
        if (!students.containsKey(id)) {
            throw new StudentNotFoundException(id);
        }

        Student updatedStudent = new Student(
                id,
                student.getStudentCode(),
                student.getFullName(),
                student.getMajor(),
                student.getGpa()
        );
        students.put(id, updatedStudent);
        return updatedStudent;
    }

    public void deleteStudent(Long id) {
        Student removedStudent = students.remove(id);
        if (removedStudent == null) {
            throw new StudentNotFoundException(id);
        }
    }
}
