import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class AttendanceParser {

    public static AttendanceRecord parseLine(String line) {

        try {

            String[] parts = line.strip().split("\\|", -1);

            if (parts.length != 4) {
                throw new IllegalArgumentException("Invalid number of fields");
            }

            String learnerId = parts[0].strip();
            String learnerName = parts[1].strip();
            String dateText = parts[2].strip();
            String status = parts[3].strip();

            if (learnerId.isEmpty() || learnerName.isEmpty()) {
                throw new IllegalArgumentException("Missing learner details");
            }

            LocalDate date = LocalDate.parse(dateText);

            if (!status.equals("P") && !status.equals("A")) {
                throw new IllegalArgumentException("Invalid attendance status");
            }

            System.out.println("Valid record: " + learnerId + " - " + learnerName);

            return new AttendanceRecord(
                    learnerId,
                    "JAVA01",
                    date,
                    status
            );

        } catch (IllegalArgumentException | DateTimeParseException e) {

            System.out.println("Malformed line: " + line);
            System.out.println("Reason: " + e.getMessage());

            return null;
        }
    }
}