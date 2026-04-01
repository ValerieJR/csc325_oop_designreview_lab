package com.mycompany.csc325_oop_designreview_lab;

public class Senior extends Student{

    //Senior constructor
    public Senior (String name, int age, int credits) {
        super(name, (short) age, credits);
        setCredits(85);
    }

    //Prints student infor, name, age, and credits
    @Override
    public String toString() {
        String result = "Senior: " + getName() + "\nAge: " + getAge() +
                "\nCredits: " + getCredits() + "\n";
        return result;
    }
}
