package lab5.java6.lab5.service;

import lab5.java6.lab5.entity.Student;

import java.util.List;

public interface StudentService {
    List<Student> findAll();

    Student findById(String id);

    Student create(Student student);

    Student update(String id, Student student);

    void deleteById(String id);
}
