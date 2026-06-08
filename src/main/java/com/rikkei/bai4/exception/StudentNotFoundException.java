package com.rikkei.bai4.exception;

public class StudentNotFoundException extends RuntimeException {
    public StudentNotFoundException(Long id) {
        super("Student not found for ID: " + id);
    }
}
