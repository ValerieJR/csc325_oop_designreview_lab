package com.mycompany.csc325_oop_designreview_lab;

public class Freshman extends Student{
    private int credits = 0;

    //Freshman constructor
    public Freshman (String name, int age, int credits) {
        super(name, (short) age);
        this.credits = credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public int getCredits(){
        return credits;
    }

    //Prints student info, name, age, and credits
    @Override
    public String toString() {
        String result = "Freshman: " + getName() + "\nAge: " + getAge() +
                "\nCredits: " + getCredits() + "\n";
        return result;
    }
}
