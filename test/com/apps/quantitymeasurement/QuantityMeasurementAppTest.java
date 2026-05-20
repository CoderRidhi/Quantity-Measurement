package com.apps.quantitymeasurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppTest {

    @Test
    public void testAddition_SameUnit_FeetPlusFeet() {

        Length actual =
                QuantityMeasurementApp
                        .demonstrateAddition(
                                1.0,
                                Length.LengthUnit.FEET,
                                2.0,
                                Length.LengthUnit.FEET);

        Length expected =
                new Length(
                        3.0,
                        Length.LengthUnit.FEET);

        assertEquals(expected, actual);
    }

    @Test
    public void testAddition_SameUnit_InchPlusInch() {

        Length actual =
                QuantityMeasurementApp
                        .demonstrateAddition(
                                6.0,
                                Length.LengthUnit.INCHES,
                                6.0,
                                Length.LengthUnit.INCHES);

        Length expected =
                new Length(
                        12.0,
                        Length.LengthUnit.INCHES);

        assertEquals(expected, actual);
    }

    @Test
    public void testAddition_CrossUnit_FeetPlusInches() {

        Length actual =
                QuantityMeasurementApp
                        .demonstrateAddition(
                                1.0,
                                Length.LengthUnit.FEET,
                                12.0,
                                Length.LengthUnit.INCHES);

        Length expected =
                new Length(
                        2.0,
                        Length.LengthUnit.FEET);

        assertEquals(expected, actual);
    }

    @Test
    public void testAddition_CrossUnit_InchPlusFeet() {

        Length actual =
                QuantityMeasurementApp
                        .demonstrateAddition(
                                12.0,
                                Length.LengthUnit.INCHES,
                                1.0,
                                Length.LengthUnit.FEET);

        Length expected =
                new Length(
                        24.0,
                        Length.LengthUnit.INCHES);

        assertEquals(expected, actual);
    }

    @Test
    public void testAddition_CrossUnit_YardPlusFeet() {

        Length actual =
                QuantityMeasurementApp
                        .demonstrateAddition(
                                1.0,
                                Length.LengthUnit.YARDS,
                                3.0,
                                Length.LengthUnit.FEET);

        Length expected =
                new Length(
                        2.0,
                        Length.LengthUnit.YARDS);

        assertEquals(expected, actual);
    }

    @Test
    public void testAddition_CrossUnit_CentimeterPlusInch() {

        Length actual =
                QuantityMeasurementApp
                        .demonstrateAddition(
                                2.54,
                                Length.LengthUnit.CENTIMETERS,
                                1.0,
                                Length.LengthUnit.INCHES);

        Length expected =
                new Length(
                        5.08,
                        Length.LengthUnit.CENTIMETERS);

        assertEquals(expected, actual);
    }

    @Test
    public void testAddition_Commutativity() {

        Length result1 =
                QuantityMeasurementApp
                        .demonstrateAddition(
                                1.0,
                                Length.LengthUnit.FEET,
                                12.0,
                                Length.LengthUnit.INCHES);

        Length result2 =
                QuantityMeasurementApp
                        .demonstrateAddition(
                                12.0,
                                Length.LengthUnit.INCHES,
                                1.0,
                                Length.LengthUnit.FEET);

        Length converted =
                result2.convertTo(
                        Length.LengthUnit.FEET);

        assertEquals(result1, converted);
    }

    @Test
    public void testAddition_WithZero() {

        Length actual =
                QuantityMeasurementApp
                        .demonstrateAddition(
                                5.0,
                                Length.LengthUnit.FEET,
                                0.0,
                                Length.LengthUnit.INCHES);

        Length expected =
                new Length(
                        5.0,
                        Length.LengthUnit.FEET);

        assertEquals(expected, actual);
    }

    @Test
    public void testAddition_NegativeValues() {

        Length actual =
                QuantityMeasurementApp
                        .demonstrateAddition(
                                5.0,
                                Length.LengthUnit.FEET,
                                -2.0,
                                Length.LengthUnit.FEET);

        Length expected =
                new Length(
                        3.0,
                        Length.LengthUnit.FEET);

        assertEquals(expected, actual);
    }

    @Test
    public void testAddition_NullSecondOperand() {

        Length length =
                new Length(
                        1.0,
                        Length.LengthUnit.FEET);

        assertThrows(
                IllegalArgumentException.class,
                () -> length.add(null));
    }

    @Test
    public void testAddition_LargeValues() {

        Length actual =
                QuantityMeasurementApp
                        .demonstrateAddition(
                                1e6,
                                Length.LengthUnit.FEET,
                                1e6,
                                Length.LengthUnit.FEET);

        Length expected =
                new Length(
                        2e6,
                        Length.LengthUnit.FEET);

        assertEquals(expected, actual);
    }

    @Test
    public void testAddition_SmallValues() {

        Length actual =
                QuantityMeasurementApp
                        .demonstrateAddition(
                                0.001,
                                Length.LengthUnit.FEET,
                                0.002,
                                Length.LengthUnit.FEET);

        Length expected =
                new Length(
                        0.003,
                        Length.LengthUnit.FEET);

        assertEquals(expected, actual);
    }
}