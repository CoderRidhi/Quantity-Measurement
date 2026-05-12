package com.apps.quantitymeasurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppTest {

    @Test
    public void testFeetEquality() {

        Length feet1 =
                new Length(1.0,
                        Length.LengthUnit.FEET);

        Length feet2 =
                new Length(1.0,
                        Length.LengthUnit.FEET);

        assertTrue(
                QuantityMeasurementApp
                        .demonstrateLengthEquality(
                                feet1,
                                feet2));
    }

    @Test
    public void testInchesEquality() {

        Length inches1 =
                new Length(1.0,
                        Length.LengthUnit.INCHES);

        Length inches2 =
                new Length(1.0,
                        Length.LengthUnit.INCHES);

        assertTrue(
                QuantityMeasurementApp
                        .demonstrateLengthEquality(
                                inches1,
                                inches2));
    }

    @Test
    public void testFeetInchesComparison() {

        assertTrue(
                QuantityMeasurementApp
                        .demonstrateLengthComparison(
                                1.0,
                                Length.LengthUnit.FEET,
                                12.0,
                                Length.LengthUnit.INCHES));
    }

    @Test
    public void testFeetInequality() {

        assertFalse(
                QuantityMeasurementApp
                        .demonstrateLengthComparison(
                                1.0,
                                Length.LengthUnit.FEET,
                                2.0,
                                Length.LengthUnit.FEET));
    }

    @Test
    public void testInchesInequality() {

        assertFalse(
                QuantityMeasurementApp
                        .demonstrateLengthComparison(
                                1.0,
                                Length.LengthUnit.INCHES,
                                2.0,
                                Length.LengthUnit.INCHES));
    }

    @Test
    public void yardEquals36Inches() {

        assertTrue(
                QuantityMeasurementApp
                        .demonstrateLengthComparison(
                                1.0,
                                Length.LengthUnit.YARDS,
                                36.0,
                                Length.LengthUnit.INCHES));
    }

    @Test
    public void centimeterEquals39Point3701Inches() {

        assertTrue(
                QuantityMeasurementApp
                        .demonstrateLengthComparison(
                                100.0,
                                Length.LengthUnit.CENTIMETERS,
                                39.3701,
                                Length.LengthUnit.INCHES));
    }

    @Test
    public void threeFeetEqualsOneYard() {

        assertTrue(
                QuantityMeasurementApp
                        .demonstrateLengthComparison(
                                3.0,
                                Length.LengthUnit.FEET,
                                1.0,
                                Length.LengthUnit.YARDS));
    }

    @Test
    public void convertFeetToInches() {

        Length actual =
                QuantityMeasurementApp
                        .demonstrateLengthConversion(
                                3.0,
                                Length.LengthUnit.FEET,
                                Length.LengthUnit.INCHES);

        Length expected =
                new Length(
                        36.0,
                        Length.LengthUnit.INCHES);

        assertTrue(
                QuantityMeasurementApp
                        .demonstrateLengthEquality(
                                actual,
                                expected));
    }

    @Test
    public void convertYardsToInchesUsingOverloadedMethod() {

        Length yards =
                new Length(
                        2.0,
                        Length.LengthUnit.YARDS);

        Length actual =
                QuantityMeasurementApp
                        .demonstrateLengthConversion(
                                yards,
                                Length.LengthUnit.INCHES);

        Length expected =
                new Length(
                        72.0,
                        Length.LengthUnit.INCHES);

        assertTrue(
                QuantityMeasurementApp
                        .demonstrateLengthEquality(
                                actual,
                                expected));
    }
}