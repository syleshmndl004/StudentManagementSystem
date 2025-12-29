package attendance;

import java.time.LocalDate;

public class AttendanceService {
    private AttendanceDAO dao = new AttendanceDAO();

    public boolean markPresent(int studentId, int courseId, LocalDate date) {
        return dao.markAttendance(new Attendance(0, studentId, courseId, date, "Present"));
    }

    public boolean markAbsent(int studentId, int courseId, LocalDate date) {
        return dao.markAttendance(new Attendance(0, studentId, courseId, date, "Absent"));
    }
}
