package lab5.java6.lab5.config;

import lab5.java6.lab5.entity.Student;
import lab5.java6.lab5.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner initStudents(StudentRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Student("SV001", "Lý Thái Tổ", 9.5, true));
                repository.save(new Student("SV002", "Lê Trọng Tấn", 4.5, true));
                repository.save(new Student("SV003", "Nguyễn Thị Minh Khai", 9.5, false));
                repository.save(new Student("SV004", "Đoàn Trung Trực", 6.0, true));
            }
        };
    }
}
