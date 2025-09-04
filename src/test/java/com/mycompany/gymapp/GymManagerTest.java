
package com.mycompany.gymapp;

import static org.junit.jupiter.api.Assertions.*;

import java.io.InputStream;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.ByteArrayInputStream;
import java.lang.reflect.Field;
import org.junit.jupiter.api.Test;

public class GymManagerTest {

    
    @Test
        public void testRegisterMemberOutput() {
            String simulatedInput = "Alice\n30\n70.5\nLose weight\n";
            InputStream originalIn = System.in;
            PrintStream originalOut = System.out;

            ByteArrayOutputStream outContent = new ByteArrayOutputStream();
            System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));
            System.setOut(new PrintStream(outContent));

            try {
                GymManager gymManager = new GymManager();
                gymManager.registerMember();

                String output = outContent.toString();
                assertTrue(output.contains("Registration successful"));

            } finally {
                System.setIn(originalIn);
                System.setOut(originalOut);
            }
        }
    @Test
        public void testAddWorkoutOutput() {
            String input = String.join("\n",
                    "Cardio Blast",  // name
                    "30",            // duration
                    "300"            // calories
            ) + "\n";

            InputStream originalIn = System.in;
            PrintStream originalOut = System.out;
            System.setIn(new ByteArrayInputStream(input.getBytes()));
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            System.setOut(new PrintStream(outputStream));

            try {
                GymManager gymManager = new GymManager();
                gymManager.addWorkout();

                String output = outputStream.toString();
                assertTrue(output.contains("Workout added"));
            } finally {
                System.setIn(originalIn);
                System.setOut(originalOut);
            }
        }
    @Test
        public void testKjToCaloriesOutput() {
        String input = "418.4\n";  // roughly 100 calories

        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        try {
            GymManager gymManager = new GymManager();
            gymManager.kjToCalories();

            String output = outputStream.toString();
            assertTrue(output.contains("kJ equals approximately"));
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
        }
    @Test
        public void testDailyCaloriesCalculation() {
        String simulatedInput = "John\n";  // exactly the input needed when calling nextLine()
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;

        try {
            System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));
            GymManager manager = new GymManager();

            // Pre-populate the manager with a member programmatically
            // (We'll use reflection since you want to avoid modifying GymManager)
            Field membersField = GymManager.class.getDeclaredField("members");
            Field countField = GymManager.class.getDeclaredField("memberCount");
            membersField.setAccessible(true);
            countField.setAccessible(true);

            GymMember tm = new GymMember("John", 25, 70, "Lose weight");
            GymMember[] membersArray = (GymMember[]) membersField.get(manager);
            membersArray[0] = tm;
            countField.setInt(manager, 1);

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            System.setOut(new PrintStream(outputStream));

            manager.dailyCalories();

            String output = outputStream.toString();
            assertTrue(output.contains("John needs 1680 calories per day"));
        } catch (ReflectiveOperationException e) {
            fail("Reflection error: " + e.getMessage());
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
        }
        public GymManagerTest() {
        } 
        
    @Test
        public void testRegisterMemberIncreasesCount() {
        GymManager manager = new GymManager();
        // simulate input or call registerMember with test inputs

        assertEquals(1, manager.getMemberCount());
        assertNotNull(manager.getMembers()[0]);
        assertEquals("John", manager.getMembers()[0].getName());
        }

}
