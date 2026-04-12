package lab5.java6.lab5.repository;

import lab5.java6.lab5.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, String> {
}
