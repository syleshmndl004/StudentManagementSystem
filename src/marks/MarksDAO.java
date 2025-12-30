package marks;

import java.util.*;

public class MarksDAO {
    private List<Marks> marksList = new ArrayList<>();

    public boolean addMarks(Marks marks) {
        return marksList.add(marks);
    }

    public boolean updateMarks(Marks marks) {
        if (marks == null) return false;
        for (int i = 0; i < marksList.size(); i++) {
            Marks m = marksList.get(i);
            if (m.getMarksId() == marks.getMarksId()) {
                marksList.set(i, marks);
                return true;
            }
            if (m.getStudentId() == marks.getStudentId() && m.getCourseId() == marks.getCourseId()) {
                marksList.set(i, marks);
                return true;
            }
        }
        return false;
    }

    public Marks getMarks(int studentId, int courseId) {
        for (Marks m : marksList) {
            if (m.getStudentId() == studentId && m.getCourseId() == courseId) {
                return m;
            }
        }
        return null;
    }

    public List<Marks> getMarksByStudent(int studentId) {
        List<Marks> result = new ArrayList<>();
        for (Marks m : marksList) {
            if (m.getStudentId() == studentId) result.add(m);
        }
        return result;
    }
}