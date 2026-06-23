package com.apps.quantitymeasurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VolumeTest {

    @Test
    public void givenZeroLitreAndZeroLitre_ShouldBeEqual() {
        Quantity<VolumeUnit> litre1 =
                new Quantity<>(0,
                        VolumeUnit.LITRE);

        Quantity<VolumeUnit> litre2 =
                new Quantity<>(0,
                        VolumeUnit.LITRE);

        assertEquals(litre1, litre2);
    }

    @Test
    public void givenOneLitreAndThousandMilliLitre_ShouldBeEqual() {
        Quantity<VolumeUnit> litre =
                new Quantity<>(1,
                        VolumeUnit.LITRE);

        Quantity<VolumeUnit> milliLitre =
                new Quantity<>(1000,
                        VolumeUnit.MILLILITRE);

        assertEquals(litre, milliLitre);
    }

    @Test
    public void givenOneLitreAndFiveHundredMilliLitre_WhenAdded_ShouldReturnOnePointFiveLitre() {
        Quantity<VolumeUnit> litre =
                new Quantity<>(1,
                        VolumeUnit.LITRE);

        Quantity<VolumeUnit> milliLitre =
                new Quantity<>(500,
                        VolumeUnit.MILLILITRE);

        Quantity<VolumeUnit> expected =
                new Quantity<>(1.5,
                        VolumeUnit.LITRE);

        assertEquals(expected,
                litre.add(milliLitre));
    }

    @Test
    public void givenFiveHundredMilliLitreAndFiveHundredMilliLitre_WhenAdded_ShouldReturnOneLitre() {
        Quantity<VolumeUnit> first =
                new Quantity<>(500,
                        VolumeUnit.MILLILITRE);

        Quantity<VolumeUnit> second =
                new Quantity<>(500,
                        VolumeUnit.MILLILITRE);

        Quantity<VolumeUnit> expected =
                new Quantity<>(1000,
                        VolumeUnit.MILLILITRE);

        assertEquals(expected,
                first.add(second));
    }

    @Test
    public void givenOneLitreAndFiveHundredMilliLitre_WhenSubtracted_ShouldReturnZeroPointFiveLitre() {
        Quantity<VolumeUnit> litre =
                new Quantity<>(1,
                        VolumeUnit.LITRE);

        Quantity<VolumeUnit> milliLitre =
                new Quantity<>(500,
                        VolumeUnit.MILLILITRE);

        Quantity<VolumeUnit> expected =
                new Quantity<>(0.5,
                        VolumeUnit.LITRE);

        assertEquals(expected,
                litre.subtract(milliLitre));
    }

    @Test
    public void givenOneLitreAndThousandMilliLitre_WhenSubtracted_ShouldReturnZeroLitre() {
        Quantity<VolumeUnit> litre =
                new Quantity<>(1,
                        VolumeUnit.LITRE);

        Quantity<VolumeUnit> milliLitre =
                new Quantity<>(1000,
                        VolumeUnit.MILLILITRE);

        Quantity<VolumeUnit> expected =
                new Quantity<>(0,
                        VolumeUnit.LITRE);

        assertEquals(expected,
                litre.subtract(milliLitre));
    }

    @Test
    public void givenTwoLitreAndOneLitre_WhenDivided_ShouldReturnTwoLitre() {
        Quantity<VolumeUnit> first =
                new Quantity<>(2,
                        VolumeUnit.LITRE);

        Quantity<VolumeUnit> second =
                new Quantity<>(1,
                        VolumeUnit.LITRE);

        Quantity<VolumeUnit> expected =
                new Quantity<>(2,
                        VolumeUnit.LITRE);

        assertEquals(expected,
                first.divide(second));
    }

    @Test
    public void givenThousandMilliLitreAndFiveHundredMilliLitre_WhenDivided_ShouldReturnTwoMilliLitre() {
        Quantity<VolumeUnit> first =
                new Quantity<>(1000,
                        VolumeUnit.MILLILITRE);

        Quantity<VolumeUnit> second =
                new Quantity<>(500,
                        VolumeUnit.MILLILITRE);

        Quantity<VolumeUnit> expected =
                new Quantity<>(2,
                        VolumeUnit.MILLILITRE);

        assertEquals(expected,
                first.divide(second));
    }

    @Test
    public void givenOneLitreAndFiveHundredMilliLitre_WhenAddedInMilliLitre_ShouldReturnFifteenHundredMilliLitre() {
        Quantity<VolumeUnit> litre =
                new Quantity<>(1,
                        VolumeUnit.LITRE);

        Quantity<VolumeUnit> milliLitre =
                new Quantity<>(500,
                        VolumeUnit.MILLILITRE);

        Quantity<VolumeUnit> expected =
                new Quantity<>(1500,
                        VolumeUnit.MILLILITRE);

        assertEquals(expected,
                litre.add(milliLitre,
                        VolumeUnit.MILLILITRE));
    }

    @Test
    public void givenNullQuantity_WhenAdd_ShouldThrowException() {
        Quantity<VolumeUnit> litre =
                new Quantity<>(1,
                        VolumeUnit.LITRE);

        assertThrows(
                IllegalArgumentException.class,
                () -> litre.add(null));
    }

    @Test
    public void givenNullQuantity_WhenSubtract_ShouldThrowException() {
        Quantity<VolumeUnit> litre =
                new Quantity<>(1,
                        VolumeUnit.LITRE);

        assertThrows(
                IllegalArgumentException.class,
                () -> litre.subtract(null));
    }

    @Test
    public void givenDivisionByZero_WhenDivide_ShouldThrowException() {
        Quantity<VolumeUnit> litre =
                new Quantity<>(1,
                        VolumeUnit.LITRE);

        Quantity<VolumeUnit> zero =
                new Quantity<>(0,
                        VolumeUnit.MILLILITRE);

        assertThrows(
                ArithmeticException.class,
                () -> litre.divide(zero));
    }
}