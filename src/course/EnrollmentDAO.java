package course;

import java.util.*;

public class EnrollmentDAO {
    private final Map<Integer, Set<Integer>> studentCourseIds = new HashMap<>();
    private final CourseDAO courseDAO;

    public EnrollmentDAO(CourseDAO courseDAO) {
        this.courseDAO = courseDAO;
    }

    public boolean enrollStudent(int studentId, int courseId) {
        studentCourseIds.putIfAbsent(studentId, new HashSet<>());
        Set<Integer> set = studentCourseIds.get(studentId);
        return set.add(courseId);
    }

    public boolean removeEnrollment(int studentId, int courseId) {
        Set<Integer> set = studentCourseIds.get(studentId);
        if (set == null) return false;
        return set.remove(courseId);
    }

    public List<Course> getCoursesByStudent(int studentId) {
        Set<Integer> ids = studentCourseIds.getOrDefault(studentId, Collections.emptySet());
        List<Course> result = new ArrayList<>();
        for (int id : ids) {
            Course c = courseDAO.getCourseById(id);
            if (c != null) result.add(c);
        }
        return result;
    }
}
