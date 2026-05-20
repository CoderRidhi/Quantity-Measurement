package com.apps.quantitymeasurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppTest {

    private static final double EPSILON = 0.01;

    @Test
    public void testFeetToInchesConversion() {

        Length length =
                new Length(
                        1.0,
                        LengthUnit.FEET);

        Length result =
                length.convertTo(
                        LengthUnit.INCHES);

        assertEquals(
                12.0,
                result.getValue(),
                EPSILON);
    }

    @Test
    public void testFeetEqualsInches() {

        Length feet =
                new Length(
                        1.0,
                        LengthUnit.FEET);

        Length inches =
                new Length(
                        12.0,
                        LengthUnit.INCHES);

        assertEquals(feet, inches);
    }

    @Test
    public void testAddFeetAndInches() {

        Length feet =
                new Length(
                        1.0,
                        LengthUnit.FEET);

        Length inches =
                new Length(
                        12.0,
                        LengthUnit.INCHES);

        Length result =
                feet.add(
                        inches,
                        LengthUnit.FEET);

        assertEquals(
                2.0,
                result.getValue(),
                EPSILON);
    }

    @Test
    public void testAddYardsAndFeet() {

        Length yards =
                new Length(
                        1.0,
                        LengthUnit.YARDS);

        Length feet =
                new Length(
                        3.0,
                        LengthUnit.FEET);

        Length result =
                yards.add(
                        feet,
                        LengthUnit.YARDS);

        assertEquals(
                2.0,
                result.getValue(),
                EPSILON);
    }

    @Test
    public void testCentimeterToInches() {

        Length cm =
                new Length(
                        2.54,
                        LengthUnit.CENTIMETERS);

        Length result =
                cm.convertTo(
                        LengthUnit.INCHES);

        assertEquals(
                1.0,
                result.getValue(),
                EPSILON);
    }

    @Test
    public void testNullUnit() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Length(
                        1.0,
                        null));
    }

    @Test
    public void testInvalidValue() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Length(
                        Double.NaN,
                        LengthUnit.FEET));
    }

    @Test
    public void testConvertToBaseUnit() {

        double result =
                LengthUnit.INCHES
                        .convertToBaseUnit(12.0);

        assertEquals(
                1.0,
                result,
                EPSILON);
    }

    @Test
    public void testConvertFromBaseUnit() {

        double result =
                LengthUnit.INCHES
                        .convertFromBaseUnit(1.0);

        assertEquals(
                12.0,
                result,
                EPSILON);
    }
}