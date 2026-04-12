package lab5.java6.lab5.api;

import lab5.java6.lab5.entity.Student;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.NoSuchElementException;

@RestController
public class FirebaseStudentRestApi {
    @GetMapping("firebase/students.json")
    public Map<String, Student> findAll() {
        return MemoryDatabase.map;
    }

    @GetMapping("firebase/students/{key}.json")
    public Student findByKey(@PathVariable("key") String key) {
        var student = MemoryDatabase.map.get(key);
        if (student == null) {
            throw new NoSuchElementException("Không tìm thấy sinh viên với key: " + key);
        }
        return student;
    }

    @PostMapping("firebase/students.json")
    public Map<String, String> create(@RequestBody Student student) {
        var key = MemoryDatabase.getKey();
        MemoryDatabase.map.put(key, student);
        return Map.of("name", key);
    }

    @PutMapping("firebase/students/{key}.json")
    public Student update(@PathVariable("key") String key, @RequestBody Student student) {
        MemoryDatabase.map.put(key, student);
        return MemoryDatabase.map.get(key);
    }

    @DeleteMapping("firebase/students/{key}.json")
    public void delete(@PathVariable("key") String key) {
        MemoryDatabase.map.remove(key);
    }
}
