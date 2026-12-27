import java.util.List;

public class AttendanceReport {

    public static void generateReport(
            List<AttendanceRecord> records,
            String learnerName) {

        int present = 0;
        int absent = 0;

        for (AttendanceRecord record : records) {

            if (record.status().equals("P")) {
                present++;
            } else {
                absent++;
            }
        }

        int total = records.size();

        double percentage = total == 0
                ? 0
                : (present * 100.0) / total;

        String title = "ATTENDANCE REPORT";

        System.out.println();
        System.out.println(title);
        System.out.println("=".repeat(60));

        System.out.println("Learner : " + learnerName.strip());

        System.out.println("-".repeat(60));

        String header = String.format(
                "%-15s %-18s %-15s",
                "Learner ID",
                "Date",
                "Status"
        );

        System.out.println(header);
        System.out.println("-".repeat(60));

        for (AttendanceRecord record : records) {

            String row = String.format(
                    "%-15s %-18s %-15s",
                    record.learnerId(),
                    record.attendanceDate(),
                    record.status()
            );

            System.out.println(row);
        }

        System.out.println("-".repeat(60));

        System.out.println(String.format(
                "Present: %d | Absent: %d | Total: %d",
                present, absent, total
        ));

        System.out.println(String.format(
                "Attendance Percentage: %.2f%%",
                percentage
        ));

        String summary = String.join(
                " | ",
                "Present: " + present,
                "Absent: " + absent,
                "Total: " + total
        );

        System.out.println(summary);

        System.out.println("=".repeat(60));

        // substring demonstration
        System.out.println(
                "Report Type: " + title.substring(0, 10)
        );
    }
}