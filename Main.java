import java.time.LocalDate;
import java.util.*;

public class Main {

    public static void main(String[] args) throws InterruptedException{

        // 1. Create Learner objects

        Learner learner1 = new Learner("L101", "Asha", "Kumar");
        Learner learner2 = new Learner("L102", "Bala", "Raj");
        Learner learner3 = new Learner("L103", "Divya", "Sharma");

        // 2. Create Course objects

        Course course1 = new Course("JAVA01", "Java Programming");

        Course sameCourse = new Course("JAVA01", "Java Programming");

        // 3. HashMap using Learner and Course as keys

        Map<Learner, Map<Course, List<AttendanceRecord>>> attendanceMap =
                new HashMap<>();

        List<AttendanceRecord> records1 = new ArrayList<>();

        records1.add(new AttendanceRecord(
                "L101", "JAVA01",
                LocalDate.of(2024, 3, 1), "P"));

        records1.add(new AttendanceRecord(
                "L101", "JAVA01",
                LocalDate.of(2024, 3, 2), "P"));

        records1.add(new AttendanceRecord(
                "L101", "JAVA01",
                LocalDate.of(2024, 3, 3), "A"));

        records1.add(new AttendanceRecord(
                "L101", "JAVA01",
                LocalDate.of(2024, 3, 4), "P"));

        records1.add(new AttendanceRecord(
                "L101", "JAVA01",
                LocalDate.of(2024, 3, 5), "P"));

        Map<Course, List<AttendanceRecord>> courseMap = new HashMap<>();

        courseMap.put(course1, records1);

        attendanceMap.put(learner1, courseMap);

        // Test HashMap key equality

        System.out.println("Course equality: " +
                course1.equals(sameCourse));

        System.out.println("Course hash codes equal: " +
                (course1.hashCode() == sameCourse.hashCode()));

        System.out.println("Attendance map lookup: " +
                attendanceMap.get(learner1).get(sameCourse).size());

        // 4. Generate attendance report

        AttendanceReport.generateReport(records1, learner1.toString());

        // 5. Parse attendance input

        System.out.println("\nATTENDANCE PARSING");
        System.out.println("-".repeat(40));

        String[] inputLines = {
                "L101|Asha|2024-03-01|P",
                "L102|Bala|2024-03-01|A",
                "L103|Divya|2024-03-01|P",
                "L104|Kiran|2024-03-01|X",
                "L105|Meena|InvalidDate|P",
                "L106|2024-03-01|P"
        };

        List<AttendanceRecord> parsedRecords = new ArrayList<>();

        for (String line : inputLines) {

            AttendanceRecord record = AttendanceParser.parseLine(line);

            if (record != null) {
                parsedRecords.add(record);
            }
        }

        // 6. Display parsed records

        System.out.println("\nSuccessfully parsed records:");

        for (AttendanceRecord record : parsedRecords) {
            System.out.println(record);
        }

        // 7. Demonstrate String classes

        System.out.println("\nSTRING DEMONSTRATION");
        try {
            StringThreadDemo.main(new String[0]);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Thread execution interrupted");
        }
    }
}