
package com.waitlist.app;

public class Course {

    private String courseName;
    private int capacity;

    public Course(String courseName, int capacity) {
        this.courseName = courseName;
        this.capacity = capacity;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public String toString() {
        return "Course: " + courseName +
                ", Capacity: " + capacity;
    }
}
