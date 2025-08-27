package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    // Happy path: someone is 25 years old
    @Test
    public void testYearsUntilHundred_normalAge() {
        int result = Main.yearsUntilHundred(25);
        assertEquals(75, result, "If age is 25 it should be 75 years until 100.");
    }

    // Edge case: someone is exactly 100
    @Test
    public void testYearsUntilHundred_ageIs100() {
        int result = Main.yearsUntilHundred(100);
        assertEquals(0, result, "If age is 100 it should be 0 years until 100.");
    }

    // Edge case: negative age (unrealistic input)
    @Test
    public void testYearsUntilHundred_negativeAge() {
        int result = Main.yearsUntilHundred(-5);
        assertEquals(105, result, "If age is 25 it should be 105 years until 100.");
    }

    // Edge case: over 100
    @Test
    public void testYearsUntilHundred_ageOver100() {
        int result = Main.yearsUntilHundred(120);
        assertEquals(-20, result, "If age is 25 it should be -20 years until 100.");
    }
}