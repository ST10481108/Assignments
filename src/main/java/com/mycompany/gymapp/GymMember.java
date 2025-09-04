package com.mycompany.gymapp;

/*
This class represets a person who it already memberof the gym
it extend the person class and adds attributees like the weight and fitness goal
*/
public class GymMember extends Person {

    //members weight in KG
    private double weight;
    //members personal goals
    private String fitnessGoal;

    public GymMember(String name, int age, double weight, String fitnessGoal) {
        super(name, age); // calling the person constuctor
        this.weight = weight;
        this.fitnessGoal = fitnessGoal;

    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getFitnessGoal() {
        return fitnessGoal;
    }

    public void setFitnessGoal(String fitnessGoal) {
        this.fitnessGoal = fitnessGoal;
    }

    
}
