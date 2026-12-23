package com.tms.model;

import com.tms.util.Guard;

public class Trainer extends Person{
   private final int trainerId;
   private final String expertiseArea;
   public Trainer(int trainerId,String expertiseArea,String firstName,String lastName,String email)
   {
       super(firstName,lastName,email);
       this.trainerId = Guard.requiredPositive(trainerId,"trainerId");
       this.expertiseArea = Guard.requireText(expertiseArea,"expertiseArea",Guard.MAX_NAME_LENGTH);
   }
   public int getTrainerId()
   {
       return  trainerId;
   }
   public String getExpertiseArea()
   {
       return expertiseArea;
   }
   @Override
    public String role()
   {
       return "Trainer";
   }
}
