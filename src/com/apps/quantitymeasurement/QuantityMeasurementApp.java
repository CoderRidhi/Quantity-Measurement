package com.apps.quantitymeasurement;

public class QuantityMeasurementApp {

        // =========================
// GENERIC SUBTRACTION
// =========================

public static <U extends IMeasurable>
Quantity<U> demonstrateSubtraction(
        Quantity<U> q1,
        Quantity<U> q2) {

    return q1.subtract(q2);
}

public static <U extends IMeasurable>
Quantity<U> demonstrateSubtraction(
        Quantity<U> q1,
        Quantity<U> q2,
        U targetUnit) {

    return q1.subtract(q2, targetUnit);
}

// =========================
// GENERIC DIVISION
// =========================

public static <U extends IMeasurable>
double demonstrateDivision(
        Quantity<U> q1,
        Quantity<U> q2) {

    return q1.divide(q2);
}

    // =========================
    // GENERIC EQUALITY
    // =========================

    public static <U extends IMeasurable>
    boolean demonstrateEquality(
            Quantity<U> q1,
            Quantity<U> q2) {

        return q1.equals(q2);
    }

    // =========================
    // GENERIC CONVERSION
    // =========================

    public static <U extends IMeasurable>
    Quantity<U> demonstrateConversion(
            Quantity<U> quantity,
            U targetUnit) {

        return quantity.convertTo(targetUnit);
    }

    // =========================
    // GENERIC ADDITION
    // =========================

    public static <U extends IMeasurable>
    Quantity<U> demonstrateAddition(
            Quantity<U> q1,
            Quantity<U> q2) {

        return q1.add(q2);
    }

    public static <U extends IMeasurable>
    Quantity<U> demonstrateAddition(
            Quantity<U> q1,
            Quantity<U> q2,
            U targetUnit) {

        return q1.add(q2, targetUnit);
    }

    // =========================
    // MAIN METHOD
    // =========================

    public static void main(String[] args) {

        System.out.println(
                "===== LENGTH OPERATIONS =====");

        Quantity<LengthUnit> foot =
                new Quantity<>(
                        1.0,
                        LengthUnit.FEET);

        Quantity<LengthUnit> inches =
                new Quantity<>(
                        12.0,
                        LengthUnit.INCHES);

        // Equality
        boolean equal =
                demonstrateEquality(
                        foot,
                        inches);

        System.out.println(
                "1 FOOT == 12 INCHES : "
                        + equal);

        // Conversion
        Quantity<LengthUnit> converted =
                demonstrateConversion(
                        foot,
                        LengthUnit.INCHES);

        System.out.println(
                "1 FOOT IN INCHES : "
                        + converted);

        // Addition
        Quantity<LengthUnit> added =
                demonstrateAddition(
                        foot,
                        inches,
                        LengthUnit.FEET);

        System.out.println(
                "1 FOOT + 12 INCHES : "
                        + added);

        // =========================

        System.out.println(
                "\n===== WEIGHT OPERATIONS =====");

        Quantity<WeightUnit> kilogram =
                new Quantity<>(
                        1.0,
                        WeightUnit.KILOGRAM);

        Quantity<WeightUnit> gram =
                new Quantity<>(
                        1000.0,
                        WeightUnit.GRAM);

        // Equality
        boolean weightEqual =
                demonstrateEquality(
                        kilogram,
                        gram);

        System.out.println(
                "1 KG == 1000 GRAM : "
                        + weightEqual);

        // Conversion
        Quantity<WeightUnit> convertedWeight =
                demonstrateConversion(
                        kilogram,
                        WeightUnit.GRAM);

        System.out.println(
                "1 KG IN GRAMS : "
                        + convertedWeight);

        // Addition
        Quantity<WeightUnit> addedWeight =
                demonstrateAddition(
                        kilogram,
                        gram,
                        WeightUnit.KILOGRAM);

        System.out.println(
                "1 KG + 1000 GRAM : "
                        + addedWeight);

        System.out.println("\n==============================");
        System.out.println("VOLUME OPERATIONS");
        System.out.println("==============================");

        Quantity<VolumeUnit> volume1 =
                new Quantity<>(
                        1.0,
                        VolumeUnit.LITRE);

        Quantity<VolumeUnit> volume2 =
                new Quantity<>(
                        1000.0,
                        VolumeUnit.MILLILITRE);

        Quantity<VolumeUnit> volume3 =
                new Quantity<>(
                        1.0,
                        VolumeUnit.GALLON);

        System.out.println(
                "1 Litre == 1000 Millilitres : "
                        + volume1.equals(volume2));

        System.out.println(
                "1 Gallon in Litres : "
                        + volume3.convertTo(
                                VolumeUnit.LITRE));

        System.out.println(
                "1 Litre + 1000 Millilitres : "
                        + volume1.add(volume2));

        System.out.println(
                "1 Litre + 1 Gallon in Millilitres : "
                        + volume1.add(
                                volume3,
                                VolumeUnit.MILLILITRE));

        // =========================
        // CROSS CATEGORY CHECK
        // =========================

        Quantity<LengthUnit> oneFoot =
        new Quantity<>(
                1.0,
                LengthUnit.FEET);

        Quantity<WeightUnit> oneKg =
                new Quantity<>(
                        1.0,
                        WeightUnit.KILOGRAM);

        Quantity<VolumeUnit> oneLitre =
                new Quantity<>(
                        1.0,
                        VolumeUnit.LITRE);

        System.out.println(
                "\nLength vs Weight : "
                        + oneFoot.equals(oneKg));

        System.out.println(
                "Length vs Volume : "
                        + oneFoot.equals(oneLitre));

        System.out.println(
                "Weight vs Volume : "
                        + oneKg.equals(oneLitre));
    }
}