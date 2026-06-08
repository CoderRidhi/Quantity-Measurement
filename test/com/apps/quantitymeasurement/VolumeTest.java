package com.apps.quantitymeasurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VolumeTest {

    private static final double EPSILON = 0.0001;

    @Test
    public void testLitreEquality() {

        Quantity<VolumeUnit> v1 =
                new Quantity<>(
                        1.0,
                        VolumeUnit.LITRE);

        Quantity<VolumeUnit> v2 =
                new Quantity<>(
                        1.0,
                        VolumeUnit.LITRE);

        assertEquals(v1, v2);
    }

    @Test
    public void testLitreToMillilitreEquality() {

        Quantity<VolumeUnit> litre =
                new Quantity<>(
                        1.0,
                        VolumeUnit.LITRE);

        Quantity<VolumeUnit> milli =
                new Quantity<>(
                        1000.0,
                        VolumeUnit.MILLILITRE);

        assertEquals(litre, milli);
    }

    @Test
    public void testGallonToLitreEquality() {

        Quantity<VolumeUnit> gallon =
                new Quantity<>(
                        1.0,
                        VolumeUnit.GALLON);

        Quantity<VolumeUnit> litre =
                new Quantity<>(
                        3.78541,
                        VolumeUnit.LITRE);

        assertEquals(gallon, litre);
    }

    @Test
    public void testConvertLitreToMillilitre() {

        Quantity<VolumeUnit> litre =
                new Quantity<>(
                        1.0,
                        VolumeUnit.LITRE);

        Quantity<VolumeUnit> result =
                litre.convertTo(
                        VolumeUnit.MILLILITRE);

        assertEquals(
                1000.0,
                result.getValue(),
                EPSILON);
    }

    @Test
    public void testConvertMillilitreToLitre() {

        Quantity<VolumeUnit> milli =
                new Quantity<>(
                        1000.0,
                        VolumeUnit.MILLILITRE);

        Quantity<VolumeUnit> result =
                milli.convertTo(
                        VolumeUnit.LITRE);

        assertEquals(
                1.0,
                result.getValue(),
                EPSILON);
    }

    @Test
    public void testConvertGallonToLitre() {

        Quantity<VolumeUnit> gallon =
                new Quantity<>(
                        1.0,
                        VolumeUnit.GALLON);

        Quantity<VolumeUnit> result =
                gallon.convertTo(
                        VolumeUnit.LITRE);

        assertEquals(
                3.78541,
                result.getValue(),
                EPSILON);
    }

    @Test
    public void testAdditionLitrePlusLitre() {

        Quantity<VolumeUnit> v1 =
                new Quantity<>(
                        1.0,
                        VolumeUnit.LITRE);

        Quantity<VolumeUnit> v2 =
                new Quantity<>(
                        2.0,
                        VolumeUnit.LITRE);

        Quantity<VolumeUnit> result =
                v1.add(v2);

        assertEquals(
                3.0,
                result.getValue(),
                EPSILON);
    }

    @Test
    public void testAdditionLitrePlusMillilitre() {

        Quantity<VolumeUnit> litre =
                new Quantity<>(
                        1.0,
                        VolumeUnit.LITRE);

        Quantity<VolumeUnit> milli =
                new Quantity<>(
                        1000.0,
                        VolumeUnit.MILLILITRE);

        Quantity<VolumeUnit> result =
                litre.add(milli);

        assertEquals(
                2.0,
                result.getValue(),
                EPSILON);
    }

    @Test
    public void testAdditionWithTargetUnit() {

        Quantity<VolumeUnit> litre =
                new Quantity<>(
                        1.0,
                        VolumeUnit.LITRE);

        Quantity<VolumeUnit> milli =
                new Quantity<>(
                        1000.0,
                        VolumeUnit.MILLILITRE);

        Quantity<VolumeUnit> result =
                litre.add(
                        milli,
                        VolumeUnit.MILLILITRE);

        assertEquals(
                2000.0,
                result.getValue(),
                EPSILON);
    }

    @Test
    public void testVolumeUnitConversionFactor() {

        assertEquals(
                1.0,
                VolumeUnit.LITRE.getConversionFactor(),
                EPSILON);

        assertEquals(
                0.001,
                VolumeUnit.MILLILITRE.getConversionFactor(),
                EPSILON);

        assertEquals(
                3.78541,
                VolumeUnit.GALLON.getConversionFactor(),
                EPSILON);
    }
}