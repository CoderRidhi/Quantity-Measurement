package com.apps.quantitymeasurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import com.apps.quantitymeasurement.QuantityMeasurementApp.Feet;
import com.apps.quantitymeasurement.QuantityMeasurementApp.Inches;

public class QuantityMeasurementAppTest {

    // =========================
    // FEET TEST CASES
    // =========================

    @Test
    public void testFeetEquality_SameValue() {

        Feet feet1 = new Feet(5.0);
        Feet feet2 = new Feet(5.0);

        assertEquals(feet1, feet2);
    }

    @Test
    public void testFeetEquality_DifferentValue() {

        Feet feet1 = new Feet(5.0);
        Feet feet2 = new Feet(6.0);

        assertNotEquals(feet1, feet2);
    }

    @Test
    public void testFeetEquality_NullComparison() {

        Feet feet = new Feet(5.0);

        assertNotEquals(null, feet);
    }

    @Test
    public void testFeetEquality_DifferentClass() {

        Feet feet = new Feet(5.0);
        Inches inches = new Inches(5.0);

        assertNotEquals(feet, inches);
    }

    @Test
    public void testFeetEquality_SameReference() {

        Feet feet = new Feet(5.0);

        assertEquals(feet, feet);
    }

    @Test
    public void testFeetEquality_NonNumericInput() {

        assertThrows(IllegalArgumentException.class, () -> {
            new Feet(Double.NaN);
        });
    }

    // =========================
    // INCHES TEST CASES
    // =========================

    @Test
    public void testInchesEquality_SameValue() {

        Inches inch1 = new Inches(10.0);
        Inches inch2 = new Inches(10.0);

        assertEquals(inch1, inch2);
    }

    @Test
    public void testInchesEquality_DifferentValue() {

        Inches inch1 = new Inches(10.0);
        Inches inch2 = new Inches(12.0);

        assertNotEquals(inch1, inch2);
    }

    @Test
    public void testInchesEquality_NullComparison() {

        Inches inches = new Inches(10.0);

        assertNotEquals(null, inches);
    }

    @Test
    public void testInchesEquality_DifferentClass() {

        Inches inches = new Inches(10.0);
        Feet feet = new Feet(10.0);

        assertNotEquals(inches, feet);
    }

    @Test
    public void testInchesEquality_SameReference() {

        Inches inches = new Inches(10.0);

        assertEquals(inches, inches);
    }

    @Test
    public void testInchesEquality_NonNumericInput() {

        assertThrows(IllegalArgumentException.class, () -> {
            new Inches(Double.NaN);
        });
    }
}