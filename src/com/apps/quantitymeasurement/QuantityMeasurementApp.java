package com.apps.quantitymeasurement;

public class QuantityMeasurementApp {

    public static boolean demonstrateEquality(
            Length length1,
            Length length2) {

        return length1.equals(length2);
    }

    public static boolean demonstrateComparison(
            double value1,
            Length.LengthUnit unit1,
            double value2,
            Length.LengthUnit unit2) {

        Length length1 =
                new Length(value1, unit1);

        Length length2 =
                new Length(value2, unit2);

        return demonstrateEquality(
                length1,
                length2);
    }

    public static Length demonstrateAddition(
            Length length1,
            Length length2) {

        return length1.add(length2);
    }

    public static Length demonstrateAddition(
            Length length1,
            Length length2,
            Length.LengthUnit targetUnit) {

        return length1.add(
                length2,
                targetUnit);
    }

    public static Length demonstrateAddition(
            double value1,
            Length.LengthUnit unit1,
            double value2,
            Length.LengthUnit unit2,
            Length.LengthUnit targetUnit) {

        Length length1 =
                new Length(value1, unit1);

        Length length2 =
                new Length(value2, unit2);

        return length1.add(
                length2,
                targetUnit);
    }

    public static void main(String[] args) {

        System.out.println(
                demonstrateAddition(
                        1.0,
                        Length.LengthUnit.FEET,
                        12.0,
                        Length.LengthUnit.INCHES,
                        Length.LengthUnit.FEET));

        System.out.println(
                demonstrateAddition(
                        1.0,
                        Length.LengthUnit.FEET,
                        12.0,
                        Length.LengthUnit.INCHES,
                        Length.LengthUnit.INCHES));

        System.out.println(
                demonstrateAddition(
                        1.0,
                        Length.LengthUnit.FEET,
                        12.0,
                        Length.LengthUnit.INCHES,
                        Length.LengthUnit.YARDS));

        System.out.println(
                demonstrateAddition(
                        5.0,
                        Length.LengthUnit.FEET,
                        -2.0,
                        Length.LengthUnit.FEET,
                        Length.LengthUnit.INCHES));
    }
}