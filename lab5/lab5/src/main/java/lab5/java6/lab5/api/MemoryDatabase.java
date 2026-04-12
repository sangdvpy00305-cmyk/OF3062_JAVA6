package lab5.java6.lab5.api;

import lab5.java6.lab5.entity.Student;

import java.util.LinkedHashMap;
import java.util.Map;

public class MemoryDatabase {
    public static final Map<String, Student> map = new LinkedHashMap<>();
    private static int sequence = 1000;

    static {
        map.put(getKey(), new Student("SV001", "Lý Thái Tổ", 9.5, true));
        map.put(getKey(), new Student("SV002", "Lê Trọng Tấn", 4.5, true));
        map.put(getKey(), new Student("SV003", "Nguyễn Thị Minh Khai", 9.5, false));
        map.put(getKey(), new Student("SV004", "Đoàn Trung Trực", 6.0, true));
    }

    private MemoryDatabase() {
    }

    public static String getKey() {
        sequence++;
        return "key_" + sequence;
    }
}
