
package com.mycompany.gymapp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class CalorieCalculatorTest {
    
    public CalorieCalculatorTest() {
    }

    @Test
    public void testCalculateCaloresBurned_cardio() {
        int result = CalorieCalculator.calculateCaloresBurned("cardio", 30);
        assertEquals(300, result);  // rate 10 x 30
    }
    @Test
    public void testCalculateCaloriesBurned_Weights() {
        int result = CalorieCalculator.calculateCaloresBurned("weights", 20);
        assertEquals(120, result);  // rate 6 x 20
    }
    @Test
    public void testCalculateCaloriesBurned_Default() {
        int result = CalorieCalculator.calculateCaloresBurned("stretching", 10);
        assertEquals(50, result);  // rate 5 x 10
    }


    @Test
    public void testCalculateDailyCalories() {
        int result = CalorieCalculator.calculateDailyCalories(70);
        assertEquals(1680, result); // 70 weight * 24
    }

    @Test
    public void testCalculateBurnedMenu() {
    }
    
}
