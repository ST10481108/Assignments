package com.mycompany.gymapp;

import java.util.Scanner;

/*
This class is for the calorie calculations such as daily and burned in workouts
*/

public class CalorieCalculator {

    //calcluates number of calores burned based on workout type and duration
    public static int calculateCaloresBurned(String workoutType , int minutes){
    int rate = 0;

    //assign calories burn rate based o nworkout
    switch (workoutType.toLowerCase()) {
        case "cardio": // rate of 10 per min 
            rate = 10;
            break;
        case "weights": // rate of 6 per min
            rate = 6;
            break;                       
        default:       // rate of 5 per min
            rate = 5;
            break;
    }

    return rate * minutes;
}

    //esitmate daily calroies intake
    public static int calculateDailyCalories(double weight){
        return(int)(weight*24);  //BMR formula 24 per KG
    }

    //interactive method that allows user to select workout type and duration anad calculates calories burned
    public static int calculateBurnedMenu(Scanner scanner){
        System.out.println("Select workout type:" );
        System.out.println("1. cardio" );
        System.out.println("2. weight training" );
        System.out.println("3. other" );
        
        System.out.print("Enter Coice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            String workoutType;
                switch (choice){
                    case 1:
                        workoutType = "cardio";
                        break;
                    case 2:
                        workoutType = "weights";
                        break;
                    default:
                        workoutType = "other";
                        break;
                }

            System.out.print("Enter duration in minutes: ");
            int minutes = scanner.nextInt();
            scanner.nextLine();

            
            int calories = calculateCaloresBurned(workoutType, minutes);
            System.out.println("Calories burned: " + calories);

                return calories;
    }
    
}
