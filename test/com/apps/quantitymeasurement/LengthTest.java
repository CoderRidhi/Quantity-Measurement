package com.apps.quantitymeasurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LengthTest {

    @Test
    public void givenZeroFeetAndZeroFeet_ShouldBeEqual() {
        Quantity<LengthUnit> feet1 =
                new Quantity<>(0,
                        LengthUnit.FEET);

        Quantity<LengthUnit> feet2 =
                new Quantity<>(0,
                        LengthUnit.FEET);

        assertEquals(feet1, feet2);
    }

    @Test
    public void givenOneFeetAndTwelveInches_ShouldBeEqual() {
        Quantity<LengthUnit> feet =
                new Quantity<>(1,
                        LengthUnit.FEET);

        Quantity<LengthUnit> inches =
                new Quantity<>(12,
                        LengthUnit.INCHES);

        assertEquals(feet, inches);
    }

    @Test
    public void givenThreeFeetAndOneYard_ShouldBeEqual() {
        Quantity<LengthUnit> feet =
                new Quantity<>(3,
                        LengthUnit.FEET);

        Quantity<LengthUnit> yard =
                new Quantity<>(1,
                        LengthUnit.YARD);

        assertEquals(feet, yard);
    }

    @Test
    public void givenOneFeetAndOneFeet_WhenAdded_ShouldReturnTwoFeet() {
        Quantity<LengthUnit> first =
                new Quantity<>(1,
                        LengthUnit.FEET);

        Quantity<LengthUnit> second =
                new Quantity<>(1,
                        LengthUnit.FEET);

        Quantity<LengthUnit> expected =
                new Quantity<>(2,
                        LengthUnit.FEET);

        assertEquals(expected,
                first.add(second));
    }

    @Test
    public void givenOneFeetAndTwelveInches_WhenAdded_ShouldReturnTwoFeet() {
        Quantity<LengthUnit> feet =
                new Quantity<>(1,
                        LengthUnit.FEET);

        Quantity<LengthUnit> inches =
                new Quantity<>(12,
                        LengthUnit.INCHES);

        Quantity<LengthUnit> expected =
                new Quantity<>(2,
                        LengthUnit.FEET);

        assertEquals(expected,
                feet.add(inches));
    }

    @Test
    public void givenTwoFeetAndTwelveInches_WhenSubtracted_ShouldReturnOneFeet() {
        Quantity<LengthUnit> feet =
                new Quantity<>(2,
                        LengthUnit.FEET);

        Quantity<LengthUnit> inches =
                new Quantity<>(12,
                        LengthUnit.INCHES);

        Quantity<LengthUnit> expected =
                new Quantity<>(1,
                        LengthUnit.FEET);

        assertEquals(expected,
                feet.subtract(inches));
    }

    @Test
    public void givenThreeFeetAndOneYard_WhenSubtracted_ShouldReturnZeroFeet() {
        Quantity<LengthUnit> feet =
                new Quantity<>(3,
                        LengthUnit.FEET);

        Quantity<LengthUnit> yard =
                new Quantity<>(1,
                        LengthUnit.YARD);

        Quantity<LengthUnit> expected =
                new Quantity<>(0,
                        LengthUnit.FEET);

        assertEquals(expected,
                feet.subtract(yard));
    }

    @Test
    public void givenTwoFeetAndOneFeet_WhenDivided_ShouldReturnTwoFeet() {
        Quantity<LengthUnit> first =
                new Quantity<>(2,
                        LengthUnit.FEET);

        Quantity<LengthUnit> second =
                new Quantity<>(1,
                        LengthUnit.FEET);

        Quantity<LengthUnit> expected =
                new Quantity<>(2,
                        LengthUnit.FEET);

        assertEquals(expected,
                first.divide(second));
    }

    @Test
    public void givenOneYardAndEighteenInches_WhenAdded_ShouldReturnFourPointFiveFeet() {
        Quantity<LengthUnit> yard =
                new Quantity<>(1,
                        LengthUnit.YARD);

        Quantity<LengthUnit> inches =
                new Quantity<>(18,
                        LengthUnit.INCHES);

        Quantity<LengthUnit> expected =
                new Quantity<>(4.5,
                        LengthUnit.FEET);

        assertEquals(
                expected,
                yard.add(inches,
                        LengthUnit.FEET));
    }

    @Test
    public void givenNullQuantity_WhenAdd_ShouldThrowException() {
        Quantity<LengthUnit> feet =
                new Quantity<>(1,
                        LengthUnit.FEET);

        assertThrows(
                IllegalArgumentException.class,
                () -> feet.add(null));
    }

    @Test
    public void givenNullQuantity_WhenSubtract_ShouldThrowException() {
        Quantity<LengthUnit> feet =
                new Quantity<>(1,
                        LengthUnit.FEET);

        assertThrows(
                IllegalArgumentException.class,
                () -> feet.subtract(null));
    }

    @Test
    public void givenDivisionByZero_WhenDivide_ShouldThrowException() {
        Quantity<LengthUnit> feet =
                new Quantity<>(1,
                        LengthUnit.FEET);

        Quantity<LengthUnit> zero =
                new Quantity<>(0,
                        LengthUnit.FEET);

        assertThrows(
                ArithmeticException.class,
                () -> feet.divide(zero));
    }
}