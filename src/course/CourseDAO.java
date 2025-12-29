package course;

import java.util.*;

public class CourseDAO {
    private final Map<Integer, Course> coursesById = new HashMap<>();

    public boolean addCourse(Course course) {
        if (course == null) return false;
        if (coursesById.containsKey(course.getCourseId())) return false;
        coursesById.put(course.getCourseId(), course);
        return true;
    }

    public boolean updateCourse(Course course) {
        if (course == null) return false;
        if (!coursesById.containsKey(course.getCourseId())) return false;
        coursesById.put(course.getCourseId(), course);
        return true;
    }

    public boolean deleteCourse(int courseId) {
        return coursesById.remove(courseId) != null;
    }

    public List<Course> getAllCourses() {
        return new ArrayList<>(coursesById.values());
    }

    public Course getCourseById(int courseId) {
        return coursesById.get(courseId);
    }
}
