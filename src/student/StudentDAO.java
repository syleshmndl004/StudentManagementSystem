package student;

import java.util.*;

public class StudentDAO {
    private final Map<Integer, Student> studentsById = new HashMap<>();

    public boolean addStudent(Student student) {
        if (student == null) return false;
        if (studentsById.containsKey(student.getStudentId())) return false;
        studentsById.put(student.getStudentId(), student);
        return true;
    }

    public boolean updateStudent(Student student) {
        if (student == null) return false;
        if (!studentsById.containsKey(student.getStudentId())) return false;
        studentsById.put(student.getStudentId(), student);
        return true;
    }

    public boolean deleteStudent(int studentId) {
        return studentsById.remove(studentId) != null;
    }

    public Student getStudentById(int studentId) {
        return studentsById.get(studentId);
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(studentsById.values());
    }
}
