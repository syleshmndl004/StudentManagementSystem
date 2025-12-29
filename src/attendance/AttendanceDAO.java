package attendance;

import java.time.LocalDate;
import java.util.*;

public class AttendanceDAO {
    private List<Attendance> records = new ArrayList<>();

    public boolean markAttendance(Attendance attendance) {
        if(!attendanceExists(attendance.getStudentId(), attendance.getCourseId(), attendance.getDate()))
            return records.add(attendance);
        return false;
    }

    public boolean attendanceExists(int studentId, int courseId, LocalDate date) {
        return records.stream().anyMatch(a ->
            a.getStudentId() == studentId && a.getCourseId() == courseId && a.getDate().equals(date)
        );
    }

    public List<Attendance> getAttendanceByStudent(int studentId) {
        List<Attendance> result = new ArrayList<>();
        for(Attendance a : records) if(a.getStudentId() == studentId) result.add(a);
        return result;
    }

    public List<Attendance> getAttendanceByCourse(int courseId) {
        List<Attendance> result = new ArrayList<>();
        for(Attendance a : records) if(a.getCourseId() == courseId) result.add(a);
        return result;
    }

    public double calculateAttendancePercentage(int studentId, int courseId) {
        long total = records.stream().filter(a -> a.getStudentId() == studentId && a.getCourseId() == courseId).count();
        long present = records.stream().filter(a -> a.getStudentId() == studentId && a.getCourseId() == courseId && a.getStatus().equalsIgnoreCase("Present")).count();
        return total == 0 ? 0 : (present * 100.0) / total;
    }
}
