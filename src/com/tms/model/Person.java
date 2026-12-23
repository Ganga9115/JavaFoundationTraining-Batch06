package com.tms.model;

import com.tms.util.Guard;

public abstract class Person {
   String firstName;
   String lastName;
   String email;

    public Person(String firstName, String lastName, String email) {
        this.firstName = Guard.requireText(firstName , "firstName" , Guard.MAX_NAME_LENGTH);
        this.lastName = Guard.requireText(lastName , "lastName" , Guard.MAX_NAME_LENGTH);;
        if(email == null || email.contains("@"))
        {
            throw new IllegalArgumentException("email must contain '@'");
        }
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public abstract String role();
}
