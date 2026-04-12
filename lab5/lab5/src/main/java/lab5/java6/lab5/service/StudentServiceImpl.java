package lab5.java6.lab5.service;

import lab5.java6.lab5.entity.Student;
import lab5.java6.lab5.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class StudentServiceImpl implements StudentService {
    private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Student> findAll() {
        return repository.findAll();
    }

    @Override
    public Student findById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy sinh viên: " + id));
    }

    @Override
    public Student create(Student student) {
        return repository.save(student);
    }

    @Override
    public Student update(String id, Student student) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("Không tìm thấy sinh viên: " + id);
        }
        student.setId(id);
        return repository.save(student);
    }

    @Override
    public void deleteById(String id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("Không tìm thấy sinh viên: " + id);
        }
        repository.deleteById(id);
    }
}
