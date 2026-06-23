package com.apps.quantitymeasurement;

public class QuantityMeasurementApp {

    public static void main(String[] args) {

        // ==========================
        // LENGTH
        // ==========================

        Quantity<LengthUnit> feet =
                new Quantity<>(1,
                        LengthUnit.FEET);

        Quantity<LengthUnit> inches =
                new Quantity<>(12,
                        LengthUnit.INCHES);

        System.out.println("===== LENGTH =====");

        System.out.println(
                "Equality : "
                        + feet.equals(inches));

        System.out.println(
                "Addition : "
                        + feet.add(inches));

        System.out.println(
                "Subtraction : "
                        + new Quantity<>(2,
                        LengthUnit.FEET)
                        .subtract(inches));

        System.out.println(
                "Division : "
                        + new Quantity<>(2,
                        LengthUnit.FEET)
                        .divide(
                                new Quantity<>(1,
                                        LengthUnit.FEET)));

        // ==========================
        // WEIGHT
        // ==========================

        Quantity<WeightUnit> kilogram =
                new Quantity<>(1,
                        WeightUnit.KILOGRAM);

        Quantity<WeightUnit> gram =
                new Quantity<>(500,
                        WeightUnit.GRAM);

        System.out.println(
                "\n===== WEIGHT =====");

        System.out.println(
                "Addition : "
                        + kilogram.add(gram));

        System.out.println(
                "Subtraction : "
                        + kilogram.subtract(gram));

        System.out.println(
                "Division : "
                        + kilogram.divide(
                                new Quantity<>(500,
                                        WeightUnit.GRAM)));

        // ==========================
        // VOLUME
        // ==========================

        Quantity<VolumeUnit> litre =
                new Quantity<>(1,
                        VolumeUnit.LITRE);

        Quantity<VolumeUnit> milliLitre =
                new Quantity<>(500,
                        VolumeUnit.MILLILITRE);

        System.out.println(
                "\n===== VOLUME =====");

        System.out.println(
                "Addition : "
                        + litre.add(milliLitre));

        System.out.println(
                "Subtraction : "
                        + litre.subtract(milliLitre));

        System.out.println(
                "Division : "
                        + litre.divide(
                                new Quantity<>(500,
                                        VolumeUnit.MILLILITRE)));
    }
}