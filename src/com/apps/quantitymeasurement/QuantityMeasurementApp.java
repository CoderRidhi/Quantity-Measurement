package com.apps.quantitymeasurement;

public class QuantityMeasurementApp {

    public static void main(String[] args) {

        // =========================
        // LENGTH FUNCTIONALITY
        // =========================

        System.out.println("===== LENGTH OPERATIONS =====");

        Length oneFoot =
                new Length(
                        1.0,
                        LengthUnit.FEET);

        Length twelveInches =
                new Length(
                        12.0,
                        LengthUnit.INCHES);

        // Equality
        System.out.println(
                "1 Foot equals 12 Inches: "
                        + oneFoot.equals(twelveInches));

        // Conversion
        Length convertedLength =
                oneFoot.convertTo(
                        LengthUnit.INCHES);

        System.out.println(
                "1 Foot in Inches: "
                        + convertedLength);


        // Addition (explicit target unit)
        Length addedLengthInYards =
                oneFoot.add(
                        twelveInches,
                        LengthUnit.YARDS);

        System.out.println(
                "1 Foot + 12 Inches in Yards: "
                        + addedLengthInYards);


        // =========================
        // WEIGHT FUNCTIONALITY
        // =========================

        System.out.println("\n===== WEIGHT OPERATIONS =====");

        QuantityWeight oneKilogram =
                new QuantityWeight(
                        1.0,
                        WeightUnit.KILOGRAM);

        QuantityWeight thousandGram =
                new QuantityWeight(
                        1000.0,
                        WeightUnit.GRAM);

        // Equality
        System.out.println(
                "1 Kilogram equals 1000 Gram: "
                        + oneKilogram.equals(thousandGram));

        // Conversion
        QuantityWeight convertedWeight =
                oneKilogram.convertTo(
                        WeightUnit.POUND);

        System.out.println(
                "1 Kilogram in Pounds: "
                        + convertedWeight);

        // Addition (implicit target unit)
        QuantityWeight addedWeight =
                oneKilogram.add(thousandGram);

        System.out.println(
                "1 Kilogram + 1000 Gram: "
                        + addedWeight);

        // Addition (explicit target unit)
        QuantityWeight addedWeightInPounds =
                oneKilogram.add(
                        thousandGram,
                        WeightUnit.POUND);

        System.out.println(
                "1 Kilogram + 1000 Gram in Pounds: "
                        + addedWeightInPounds);
    }
}