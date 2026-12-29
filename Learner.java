
package com.waitlist.app;

import java.time.LocalDate;

public class Learner implements Comparable<Learner> {

    private int id;
    private String name;
    private String courseName;
    private int score;
    private LocalDate registrationDate;
    private int seniority;

    public Learner(int id, String name, String courseName,
                   int score, LocalDate registrationDate, int seniority) {
        this.id = id;
        this.name = name;
        this.courseName = courseName;
        this.score = score;
        this.registrationDate = registrationDate;
        this.seniority = seniority;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getScore() {
        return score;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public int getSeniority() {
        return seniority;
    }

    // Natural ordering: highest score first
    @Override
    public int compareTo(Learner other) {
        return Integer.compare(other.score, this.score);
    }

    // Same ID means duplicate learner registration
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Learner)) {
            return false;
        }

        Learner other = (Learner) obj;
        return this.id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return "Learner{id=" + id +
                ", name='" + name + '\'' +
                ", course='" + courseName + '\'' +
                ", score=" + score +
                ", registrationDate=" + registrationDate +
                ", seniority=" + seniority +
                '}';
    }
}
