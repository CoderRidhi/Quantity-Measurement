package com.apps.quantitymeasurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppTest {

    @Test
    public void testAddition_ExplicitTargetUnit_Feet() {

        Length actual =
                QuantityMeasurementApp
                        .demonstrateAddition(
                                1.0,
                                Length.LengthUnit.FEET,
                                12.0,
                                Length.LengthUnit.INCHES,
                                Length.LengthUnit.FEET);

        Length expected =
                new Length(
                        2.0,
                        Length.LengthUnit.FEET);

        assertEquals(expected, actual);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_Inches() {

        Length actual =
                QuantityMeasurementApp
                        .demonstrateAddition(
                                1.0,
                                Length.LengthUnit.FEET,
                                12.0,
                                Length.LengthUnit.INCHES,
                                Length.LengthUnit.INCHES);

        Length expected =
                new Length(
                        24.0,
                        Length.LengthUnit.INCHES);

        assertEquals(expected, actual);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_Yards() {

        Length actual =
                QuantityMeasurementApp
                        .demonstrateAddition(
                                1.0,
                                Length.LengthUnit.FEET,
                                12.0,
                                Length.LengthUnit.INCHES,
                                Length.LengthUnit.YARDS);

        Length expected =
                new Length(
                        0.6667,
                        Length.LengthUnit.YARDS);

        assertEquals(expected, actual);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_Centimeters() {

        Length actual =
                QuantityMeasurementApp
                        .demonstrateAddition(
                                1.0,
                                Length.LengthUnit.INCHES,
                                1.0,
                                Length.LengthUnit.INCHES,
                                Length.LengthUnit.CENTIMETERS);

        Length expected =
                new Length(
                        5.08,
                        Length.LengthUnit.CENTIMETERS);

        assertEquals(expected, actual);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_SameAsFirstOperand() {

        Length actual =
                QuantityMeasurementApp
                        .demonstrateAddition(
                                2.0,
                                Length.LengthUnit.YARDS,
                                3.0,
                                Length.LengthUnit.FEET,
                                Length.LengthUnit.YARDS);

        Length expected =
                new Length(
                        3.0,
                        Length.LengthUnit.YARDS);

        assertEquals(expected, actual);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_SameAsSecondOperand() {

        Length actual =
                QuantityMeasurementApp
                        .demonstrateAddition(
                                2.0,
                                Length.LengthUnit.YARDS,
                                3.0,
                                Length.LengthUnit.FEET,
                                Length.LengthUnit.FEET);

        Length expected =
                new Length(
                        9.0,
                        Length.LengthUnit.FEET);

        assertEquals(expected, actual);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_Commutativity() {

        Length result1 =
                QuantityMeasurementApp
                        .demonstrateAddition(
                                1.0,
                                Length.LengthUnit.FEET,
                                12.0,
                                Length.LengthUnit.INCHES,
                                Length.LengthUnit.YARDS);

        Length result2 =
                QuantityMeasurementApp
                        .demonstrateAddition(
                                12.0,
                                Length.LengthUnit.INCHES,
                                1.0,
                                Length.LengthUnit.FEET,
                                Length.LengthUnit.YARDS);

        assertEquals(result1, result2);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_WithZero() {

        Length actual =
                QuantityMeasurementApp
                        .demonstrateAddition(
                                5.0,
                                Length.LengthUnit.FEET,
                                0.0,
                                Length.LengthUnit.INCHES,
                                Length.LengthUnit.YARDS);

        Length expected =
                new Length(
                        1.6667,
                        Length.LengthUnit.YARDS);

        assertEquals(expected, actual);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_NegativeValues() {

        Length actual =
                QuantityMeasurementApp
                        .demonstrateAddition(
                                5.0,
                                Length.LengthUnit.FEET,
                                -2.0,
                                Length.LengthUnit.FEET,
                                Length.LengthUnit.INCHES);

        Length expected =
                new Length(
                        36.0,
                        Length.LengthUnit.INCHES);

        assertEquals(expected, actual);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_NullTargetUnit() {

        Length length1 =
                new Length(
                        1.0,
                        Length.LengthUnit.FEET);

        Length length2 =
                new Length(
                        12.0,
                        Length.LengthUnit.INCHES);

        assertThrows(
                IllegalArgumentException.class,
                () -> length1.add(
                        length2,
                        null));
    }

    @Test
    public void testAddition_ExplicitTargetUnit_LargeToSmallScale() {

        Length actual =
                QuantityMeasurementApp
                        .demonstrateAddition(
                                1000.0,
                                Length.LengthUnit.FEET,
                                500.0,
                                Length.LengthUnit.FEET,
                                Length.LengthUnit.INCHES);

        Length expected =
                new Length(
                        18000.0,
                        Length.LengthUnit.INCHES);

        assertEquals(expected, actual);
    }

    @Test
    public void testAddition_ExplicitTargetUnit_SmallToLargeScale() {

        Length actual =
                QuantityMeasurementApp
                        .demonstrateAddition(
                                12.0,
                                Length.LengthUnit.INCHES,
                                12.0,
                                Length.LengthUnit.INCHES,
                                Length.LengthUnit.YARDS);

        Length expected =
                new Length(
                        0.6667,
                        Length.LengthUnit.YARDS);

        assertEquals(expected, actual);
    }
}