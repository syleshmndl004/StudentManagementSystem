 package reports;
import attendance.AttendanceDAO;
import course.Course;
import course.CourseDAO;
import course.EnrollmentDAO;
import java.util.*;
import marks.Marks;
import marks.MarksDAO;
import student.Student;
import student.StudentDAO;

public class ReportDAO {
    private final StudentDAO studentDAO;
    private final CourseDAO courseDAO;
    private final EnrollmentDAO enrollmentDAO;
    private final AttendanceDAO attendanceDAO;
    private final MarksDAO marksDAO;

    public ReportDAO(StudentDAO studentDAO, CourseDAO courseDAO, AttendanceDAO attendanceDAO, MarksDAO marksDAO) {
        this.studentDAO = studentDAO;
        this.courseDAO = courseDAO;
        this.enrollmentDAO = new EnrollmentDAO(courseDAO);
        this.attendanceDAO = attendanceDAO;
        this.marksDAO = marksDAO;
    }

    public StudentReport generateStudentReport(int studentId) {
        List<Course> courses = enrollmentDAO.getCoursesByStudent(studentId);
        List<Marks> marks = marksDAO.getMarksByStudent(studentId);
        double attendanceAvg = 0.0;
        if (!courses.isEmpty()) {
            double sum = 0.0;
            for (Course c : courses) {
                sum += attendanceDAO.calculateAttendancePercentage(studentId, c.getCourseId());
            }
            attendanceAvg = sum / courses.size();
        }
        return new StudentReport(studentId, courses, marks, attendanceAvg);
    }

    public Map<Course, Double> generateCourseAttendanceReport(int courseId) {
        Map<Course, Double> report = new HashMap<>();
        Course course = courseDAO.getCourseById(courseId);
        if (course == null) return report;

        List<attendance.Attendance> courseRecords = attendanceDAO.getAttendanceByCourse(courseId);
        if (courseRecords.isEmpty()) {
            report.put(course, 0.0);
            return report;
        }
        Set<Integer> studentIds = new HashSet<>();
        for (attendance.Attendance a : courseRecords) studentIds.add(a.getStudentId());
        double sum = 0.0;
        for (int sid : studentIds) {
            sum += attendanceDAO.calculateAttendancePercentage(sid, courseId);
        }
        double avg = sum / studentIds.size();
        report.put(course, avg);
        return report;
    }

    public List<Student> getDefaulterList(double minAttendance) {
        List<Student> defaulters = new ArrayList<>();
        for (Student s : studentDAO.getAllStudents()) {
            List<Course> courses = enrollmentDAO.getCoursesByStudent(s.getStudentId());
            if (courses.isEmpty()) {
                defaulters.add(s);
                continue;
            }
            double sum = 0.0;
            for (Course c : courses) {
                sum += attendanceDAO.calculateAttendancePercentage(s.getStudentId(), c.getCourseId());
            }
            double avg = sum / courses.size();
            if (avg < minAttendance) defaulters.add(s);
        }
        return defaulters;
    }
}
