package com.apps.quantitymeasurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class WeightTest {

    @Test
    public void givenZeroGramAndZeroGram_ShouldBeEqual() {
        Quantity<WeightUnit> gram1 =
                new Quantity<>(0,
                        WeightUnit.GRAM);

        Quantity<WeightUnit> gram2 =
                new Quantity<>(0,
                        WeightUnit.GRAM);

        assertEquals(gram1, gram2);
    }

    @Test
    public void givenOneKilogramAndThousandGram_ShouldBeEqual() {
        Quantity<WeightUnit> kilogram =
                new Quantity<>(1,
                        WeightUnit.KILOGRAM);

        Quantity<WeightUnit> gram =
                new Quantity<>(1000,
                        WeightUnit.GRAM);

        assertEquals(kilogram, gram);
    }

    @Test
    public void givenOneKilogramAndFiveHundredGram_WhenAdded_ShouldReturnOnePointFiveKilogram() {

        Quantity<WeightUnit> kilogram =
                new Quantity<>(1,
                        WeightUnit.KILOGRAM);

        Quantity<WeightUnit> gram =
                new Quantity<>(500,
                        WeightUnit.GRAM);

        Quantity<WeightUnit> expected =
                new Quantity<>(1.5,
                        WeightUnit.KILOGRAM);

        assertEquals(expected,
                kilogram.add(gram));
    }

    @Test
    public void givenFiveHundredGramAndFiveHundredGram_WhenAdded_ShouldReturnThousandGram() {

        Quantity<WeightUnit> first =
                new Quantity<>(500,
                        WeightUnit.GRAM);

        Quantity<WeightUnit> second =
                new Quantity<>(500,
                        WeightUnit.GRAM);

        Quantity<WeightUnit> expected =
                new Quantity<>(1000,
                        WeightUnit.GRAM);

        assertEquals(expected,
                first.add(second));
    }

    @Test
    public void givenTwoKilogramAndFiveHundredGram_WhenSubtracted_ShouldReturnOnePointFiveKilogram() {

        Quantity<WeightUnit> kilogram =
                new Quantity<>(2,
                        WeightUnit.KILOGRAM);

        Quantity<WeightUnit> gram =
                new Quantity<>(500,
                        WeightUnit.GRAM);

        Quantity<WeightUnit> expected =
                new Quantity<>(1.5,
                        WeightUnit.KILOGRAM);

        assertEquals(expected,
                kilogram.subtract(gram));
    }

    @Test
    public void givenOneKilogramAndThousandGram_WhenSubtracted_ShouldReturnZeroKilogram() {

        Quantity<WeightUnit> kilogram =
                new Quantity<>(1,
                        WeightUnit.KILOGRAM);

        Quantity<WeightUnit> gram =
                new Quantity<>(1000,
                        WeightUnit.GRAM);

        Quantity<WeightUnit> expected =
                new Quantity<>(0,
                        WeightUnit.KILOGRAM);

        assertEquals(expected,
                kilogram.subtract(gram));
    }

    @Test
    public void givenTwoKilogramAndOneKilogram_WhenDivided_ShouldReturnTwoKilogram() {

        Quantity<WeightUnit> first =
                new Quantity<>(2,
                        WeightUnit.KILOGRAM);

        Quantity<WeightUnit> second =
                new Quantity<>(1,
                        WeightUnit.KILOGRAM);

        Quantity<WeightUnit> expected =
                new Quantity<>(2,
                        WeightUnit.KILOGRAM);

        assertEquals(expected,
                first.divide(second));
    }

    @Test
    public void givenThousandGramAndFiveHundredGram_WhenDivided_ShouldReturnTwoGram() {

        Quantity<WeightUnit> first =
                new Quantity<>(1000,
                        WeightUnit.GRAM);

        Quantity<WeightUnit> second =
                new Quantity<>(500,
                        WeightUnit.GRAM);

        Quantity<WeightUnit> expected =
                new Quantity<>(2,
                        WeightUnit.GRAM);

        assertEquals(expected,
                first.divide(second));
    }

    @Test
    public void givenOneKilogramAndFiveHundredGram_WhenAddedInGram_ShouldReturnFifteenHundredGram() {

        Quantity<WeightUnit> kilogram =
                new Quantity<>(1,
                        WeightUnit.KILOGRAM);

        Quantity<WeightUnit> gram =
                new Quantity<>(500,
                        WeightUnit.GRAM);

        Quantity<WeightUnit> expected =
                new Quantity<>(1500,
                        WeightUnit.GRAM);

        assertEquals(expected,
                kilogram.add(gram,
                        WeightUnit.GRAM));
    }

    @Test
    public void givenNullQuantity_WhenAdd_ShouldThrowException() {

        Quantity<WeightUnit> kilogram =
                new Quantity<>(1,
                        WeightUnit.KILOGRAM);

        assertThrows(
                IllegalArgumentException.class,
                () -> kilogram.add(null));
    }

    @Test
    public void givenNullQuantity_WhenSubtract_ShouldThrowException() {

        Quantity<WeightUnit> kilogram =
                new Quantity<>(1,
                        WeightUnit.KILOGRAM);

        assertThrows(
                IllegalArgumentException.class,
                () -> kilogram.subtract(null));
    }

    @Test
    public void givenDivisionByZero_WhenDivide_ShouldThrowException() {

        Quantity<WeightUnit> kilogram =
                new Quantity<>(1,
                        WeightUnit.KILOGRAM);

        Quantity<WeightUnit> zero =
                new Quantity<>(0,
                        WeightUnit.GRAM);

        assertThrows(
                ArithmeticException.class,
                () -> kilogram.divide(zero));
    }

    @Test
    public void givenOneKilogramAndTwoKilogram_ShouldNotBeEqual() {

        Quantity<WeightUnit> first =
                new Quantity<>(1,
                        WeightUnit.KILOGRAM);

        Quantity<WeightUnit> second =
                new Quantity<>(2,
                        WeightUnit.KILOGRAM);

        assertNotEquals(first, second);
    }
}