package com.mycompany.gymapp;

import java.util.Scanner;

/*
The GymManager class serves class serves as main controller for the management system.
It handles member registration, workouts tracking , calories calculations and food energy converters
Concepts applied:
Arrays: 
 *   - Used to store multiple GymMember, Workout, and FoodItem objects.
Loops:
 *   - Used throughout the program (e.g., in menu control, searching members, displaying workouts).
Inheritance:
 *   - GymMember extends Person (demonstrating basic inheritance).
Constructors:
 *   - Used to initialize GymMember, Workout, and FoodItem objects with their properties.
Information Hiding:
 *   - All fields are private and accessed via getters/setters (encapsulation).
Unit Testing:
 *   - Unit tests were created in a separate test class to verify functionality such as 
 *     calorie calculations, member registration, and workout management.
Console Report Output:
 *   - All outputs are presented clearly in the console with headings and user-friendly formatting.
This implementation demonstrates the ability to solve a practical problem (gym tracking)
*/

public class GymManager {

    // Scanner for user input
    private Scanner scanner = new Scanner(System.in);
    
    //Arrays to store members, workouts, and food items(max 10)
    private GymMember[] members = new GymMember[10];
    private Workout[] workouts = new Workout[10];
    private FoodItem[] foodItems = new FoodItem[10];
    
    // Counters for tracking how many members and workouts are stored
    private int memberCount = 0;
    private int workoutCount = 0;

    //contructor to inilialize data
    public GymManager(){
        scanner  = new Scanner(System.in);
        foodItems = new FoodItem[10];
    
    }
    
    /*
    Starts the main App loop by displaying menu and user choices
    */
    public void start(){
        int choice;

        //Main menu loop
        do{
            //Displaying the menu format
            System.out.println("\n=================================");
            System.out.println("        GYM MANAGEMENT MENU      " );
            System.out.println("=================================" );
            System.out.println("(1)Register New Member" );
            System.out.println("(2)Add a workout" );
            System.out.println("(3)View All Workout" );
            System.out.println("(4)Calculate Calories Burned" );
            System.out.println("(5)Convert Food Energy to Calories(KJ -️ Cal)" );
            System.out.println("(6)Estimate Daily Calorie Needs/WEIGHT LOSS !!!(Members must be registered)" );
            System.out.println("(7)Exit" );
            System.out.println("=================================" );
            System.out.println("Enter you choice: " );

            //read user choice
            choice = scanner.nextInt();
            scanner.nextLine();  //consume newLine

            //handle user choice
            switch(choice){
                case 1:
                    registerMember();
                    break;
                case 2:
                    addWorkout();
                    break;
                case 3:
                    viewWorkouts();
                    break;
                case 4:
                    calculateCaloresBurned();
                    break;
                case 5:
                    kjToCalories();
                    break;
                case 6:
                    dailyCalories();
                    break;
                case 7:
                    System.out.println("Exiting");
                    break;
                default: System.out.println("Invalid");
            }
        }while (choice != 7);  // repeat until app is exited
    }

    public void registerMember(){
        // check if member limit reached
        if(memberCount >= members.length){
            System.out.println("Limit reached");
            return;
        }
        //collect member info
        System.out.print("    Enter name: ");
        String name = scanner.nextLine();

        System.out.print("    Enter age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("    Enter Weight: ");
        double weight = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("    Enter Goal: ");
        String goal = scanner.nextLine();

        // Store member
        members[memberCount] = new GymMember(name, age, weight, goal);
        memberCount++;

        System.out.println("--Registration successful--");
    }

    /*
    Displays all stored workouts
    */
    protected void viewWorkouts(){
        System.out.println("--Workouts--");
        for(Workout workout : workouts){
            if(workout != null){
                workout.displayWorkout();
            }
        }
    }
    /*
    Launches the calories burnt calculator
    */
    protected void calculateCaloresBurned(){
        int caloriesBurned = CalorieCalculator.calculateBurnedMenu(scanner);
        System.out.println("Approximately burned :" + caloriesBurned + "calories");
    }
    /*
    Displays food items and thier KJ to calorie values
    */
    protected void lookupFoodCalories(){
        System.out.println("Food calarie check(Enter kilojoules(kj) value of food):");
        boolean found = false;

        for(FoodItem food : foodItems){
            if (food != null){ 
                double kj = food.getCalories() * 4.184;
                System.out.printf("%s: %.2f kJ (%d cal)\n", food.getName(), kj, food.getCalories());
                found = true;
            }
        }

        if(!found){
            System.out.println("No food items available");
        }
    }
    /*
    Calculates daily calories for selected member
    */
    protected void dailyCalories(){
        if(memberCount ==0){
            System.out.println("No Members Registed");
            return;
        }

        //asks for members name
        System.out.println("Enter member name: ");
        String inputName = scanner.nextLine().trim();

        GymMember foundMember = null;
        
        //searches for member
        for(int i = 0 ; i < memberCount; i++){
            if(members[i].getName().equalsIgnoreCase(inputName)){
                foundMember = members[i];
                break;
            } 
        }
        if(foundMember == null){
            System.out.println("member not found");
            return;
        }

        //Calculates daily calories
        int calories = CalorieCalculator.calculateDailyCalories(foundMember.getWeight());
        System.out.println(foundMember.getName() + " needs " + calories + " calories per day (eating less that this will result in weight loss)!!!(refer to KJ to cal to eat less for weight loss)");
    }
    /*
    Adds workouts to workout array
    */
    protected void addWorkout(){
        if(workoutCount >= workouts.length){
            System.out.println("Workout list is full");
            return;
        }

        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter duration(min): ");
        int duration = scanner.nextInt();

        System.out.print("Enter calories burned: ");
        int calories = scanner.nextInt();
        scanner.nextLine();

        //creates and stores new workouts
        Workout newWorkout = new Workout(name, duration, calories);
        workouts[workoutCount] = newWorkout;
        workoutCount++;

        System.out.println("Workout added");
    }
    /*
    converts kilojoules to calories with a formula
    */
    protected void kjToCalories(){
        System.out.print("Enter energy in Kilojoules(KJ) of the food item: ");
        double kj = scanner.nextDouble();
        scanner.nextLine();

        double calaries = kj / 4.184 ; 

        System.out.printf("%.2f kJ equals approximately %.2f calories.\n", kj, calaries);
    }
    /*
    Adds a test member for unit testing 
    */
    public void addTestMember(GymMember member) {
    if (memberCount < members.length) {
        members[memberCount++] = member;
    }
    }
    
    //getters for unit testing 
    GymMember[] getMembers() {
    return members;
}

int getMemberCount() {
    return memberCount;
}

int getWorkoutCount() {
    return workoutCount;
}
   
    
}
