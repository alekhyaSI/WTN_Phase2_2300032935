package com.wtn.student.exception;
public class DuplicateStudentException extends RuntimeException { public DuplicateStudentException(String email){super("Student email already exists: "+email);} }
