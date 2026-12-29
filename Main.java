
package com.waitlist.app;

import java.time.LocalDate;
import java.util.*;

public class Main {
    
    public static int calculateCapacity(List<? extends Course> courses) {

        int total = 0;

        for (Course course : courses) {
            total += course.getCapacity();
        }

        return total;
    }

    public static void main(String[] args) {

        List<Learner> registrations = new ArrayList<>();

        registrations.add(new Learner(101, "Asha", "Java",
                90, LocalDate.of(2026, 1, 10), 3));

        registrations.add(new Learner(102, "Bala", "Python",
                85, LocalDate.of(2026, 1, 8), 5));

        registrations.add(new Learner(103, "Charan", "Java",
                95, LocalDate.of(2026, 1, 12), 2));

        registrations.add(new Learner(104, "Divya", "Python",
                88, LocalDate.of(2026, 1, 9), 4));

        registrations.add(new Learner(105, "Ezhil", "Java",
                80, LocalDate.of(2026, 1, 11), 1));

        registrations.add(new Learner(101, "Asha", "Java",
                90, LocalDate.of(2026, 1, 10), 3));

        System.out.println("===== TASK 1: PRIORITY QUEUE =====");

        PriorityQueue<Learner> waitlist = new PriorityQueue<>(
                Comparator.comparing(Learner::getRegistrationDate)
                        .thenComparing(
                                Comparator.comparingInt(
                                        Learner::getSeniority).reversed()
                        )
        );

        waitlist.addAll(registrations);

        System.out.println("Learner promotion order:");

        while (!waitlist.isEmpty()) {
            System.out.println(waitlist.poll());
        }

        System.out.println("\n===== TASK 2: HASHSET =====");

        Set<Learner> uniqueLearners = new HashSet<>();

        for (Learner learner : registrations) {
            uniqueLearners.add(learner);
        }

        int duplicatesRemoved =
                registrations.size() - uniqueLearners.size();

        System.out.println("Original registrations: " +
                registrations.size());

        System.out.println("Unique registrations: " +
                uniqueLearners.size());

        System.out.println("Duplicates removed: " +
                duplicatesRemoved);

        System.out.println("\n===== TASK 3: FINAL ROSTER =====");

        List<Learner> roster = new ArrayList<>(uniqueLearners);

        Comparator<Learner> rosterComparator =
                Comparator.comparing(Learner::getCourseName)
                        .thenComparing(
                                Comparator.comparingInt(
                                        Learner::getScore).reversed()
                        )
                        .thenComparing(Learner::getName);

        roster.sort(rosterComparator);

        for (Learner learner : roster) {
            System.out.println(learner);
        }

        System.out.println("\nComparable: Natural ordering by score.");
        System.out.println("Comparator: Custom ordering by course, score and name.");


        System.out.println("\n===== TASK 4: TREESET =====");

        TreeSet<Learner> scoreRanking = new TreeSet<>(
                Comparator.comparingInt(Learner::getScore)
                        .reversed()
                        .thenComparingInt(Learner::getId)
        );

        scoreRanking.addAll(uniqueLearners);

        System.out.println("Learners sorted by score:");

        for (Learner learner : scoreRanking) {
            System.out.println(learner);
        }

        List<Course> courses = new ArrayList<>();

        courses.add(new Course("Java", 30));
        courses.add(new Course("Python", 20));
        courses.add(new Course("React", 25));

        System.out.println("Total course capacity: " +
                calculateCapacity(courses));

        System.out.println("\n===== TASK 5: UTILITY METHODS =====");

        Integer[] scores = {90, 75, 95, 80, 85};

        Arrays.sort(scores);

        System.out.println("Sorted scores: " +
                Arrays.toString(scores));


        int position = Arrays.binarySearch(scores, 90);

        System.out.println("90 found at index: " + position);

        Collections.reverse(roster);

        System.out.println("Reversed roster:");

        for (Learner learner : roster) {
            System.out.println(learner.getName());
        }

        List<Learner> readOnlyRoster =
                Collections.unmodifiableList(roster);

        System.out.println("Read-only roster size: " +
                readOnlyRoster.size());
    }
}
