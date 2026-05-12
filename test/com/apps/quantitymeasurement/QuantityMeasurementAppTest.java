package com.apps.quantitymeasurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppTest {

    // Test Feet equality
    @Test
    public void testFeetEquality() {

        Length feet1 = new Length(1.0, Length.LengthUnit.FEET);
        Length feet2 = new Length(1.0, Length.LengthUnit.FEET);

        assertEquals(feet1, feet2);
    }

    // Test Inches equality
    @Test
    public void testInchesEquality() {

        Length inches1 = new Length(1.0, Length.LengthUnit.INCHES);
        Length inches2 = new Length(1.0, Length.LengthUnit.INCHES);

        assertEquals(inches1, inches2);
    }

    // Test Feet and Inches comparison
    @Test
    public void testFeetInchesComparison() {

        Length feet = new Length(1.0, Length.LengthUnit.FEET);
        Length inches = new Length(12.0, Length.LengthUnit.INCHES);

        assertEquals(feet, inches);
    }

    // Test Feet inequality
    @Test
    public void testFeetInequality() {

        Length feet1 = new Length(1.0, Length.LengthUnit.FEET);
        Length feet2 = new Length(2.0, Length.LengthUnit.FEET);

        assertNotEquals(feet1, feet2);
    }

    // Test Inches inequality
    @Test
    public void testInchesInequality() {

        Length inches1 = new Length(1.0, Length.LengthUnit.INCHES);
        Length inches2 = new Length(2.0, Length.LengthUnit.INCHES);

        assertNotEquals(inches1, inches2);
    }

    // Test Cross Unit inequality
    @Test
    public void testCrossUnitInequality() {

        Length feet = new Length(1.0, Length.LengthUnit.FEET);
        Length inches = new Length(10.0, Length.LengthUnit.INCHES);

        assertNotEquals(feet, inches);
    }

    // Test Multiple Feet comparison
    @Test
    public void testMultipleFeetComparison() {

        Length feet = new Length(2.0, Length.LengthUnit.FEET);
        Length inches = new Length(24.0, Length.LengthUnit.INCHES);

        assertEquals(feet, inches);
    }

    // Test same reference
    @Test
    public void testSameReference() {

        Length length = new Length(1.0, Length.LengthUnit.FEET);

        assertEquals(length, length);
    }

    // Test null comparison
    @Test
    public void testNullComparison() {

        Length length = new Length(1.0, Length.LengthUnit.FEET);

        assertNotEquals(null, length);
    }

    // Test invalid numeric input
    @Test
    public void testInvalidNumericInput() {

        assertThrows(IllegalArgumentException.class, () -> {
            new Length(Double.NaN, Length.LengthUnit.FEET);
        });
    }

    // Test null unit
    @Test
    public void testNullUnit() {

        assertThrows(IllegalArgumentException.class, () -> {
            new Length(1.0, null);
        });
    }
}