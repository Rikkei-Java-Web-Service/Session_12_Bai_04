package com.rikkei.bai4.service;

import com.rikkei.bai4.exception.StudentNotFoundException;
import com.rikkei.bai4.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    private final List<Student> students = new ArrayList<>();
    private long idCounter = 1;

    public List<Student> getAll() {
        return students;
    }

    public Student getById(Long id) {
        return students.stream().filter(s -> s.getId().equals(id)).findFirst()
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public Student save(Student student) {
        student.setId(idCounter++);
        students.add(student);
        return student;
    }

    public Student update(Long id, Student studentDetails) {
        Student existing = getById(id);
        existing.setStudentCode(studentDetails.getStudentCode());
        existing.setFullName(studentDetails.getFullName());
        existing.setMajor(studentDetails.getMajor());
        existing.setGpa(studentDetails.getGpa());
        return existing;
    }

    public void delete(Long id) {
        Student existing = getById(id);
        students.remove(existing);
    }
}
