
import java.time.LocalDate;

public record AttendanceRecord(
        String learnerId,
        String courseId,
        LocalDate attendanceDate,
        String status
) {
}