package com.apps.quantitymeasurement;

public class QuantityMeasurementApp {

    /**
     * Demonstrate equality
     */
    public static boolean demonstrateLengthEquality(
            Length length1,
            Length length2) {

        return length1.equals(length2);
    }

    /**
     * Demonstrate comparison
     */
    public static boolean demonstrateLengthComparison(
            double value1,
            Length.LengthUnit unit1,
            double value2,
            Length.LengthUnit unit2) {

        Length length1 =
                new Length(value1, unit1);

        Length length2 =
                new Length(value2, unit2);

        return demonstrateLengthEquality(
                length1,
                length2);
    }

    /**
     * Conversion method
     */
    public static Length demonstrateLengthConversion(
            double value,
            Length.LengthUnit fromUnit,
            Length.LengthUnit toUnit) {

        Length length =
                new Length(value, fromUnit);

        return length.convertTo(toUnit);
    }

    /**
     * Overloaded conversion method
     */
    public static Length demonstrateLengthConversion(
            Length length,
            Length.LengthUnit toUnit) {

        return length.convertTo(toUnit);
    }

    /**
     * Addition method
     */
    public static Length demonstrateAddition(
            Length length1,
            Length length2) {

        return length1.add(length2);
    }

    /**
     * Overloaded addition method
     */
    public static Length demonstrateAddition(
            double value1,
            Length.LengthUnit unit1,
            double value2,
            Length.LengthUnit unit2) {

        Length length1 =
                new Length(value1, unit1);

        Length length2 =
                new Length(value2, unit2);

        return length1.add(length2);
    }

    /**
     * Main method
     */
    public static void main(String[] args) {

        Length result1 =
                demonstrateAddition(
                        1.0,
                        Length.LengthUnit.FEET,
                        12.0,
                        Length.LengthUnit.INCHES);

        System.out.println(result1);

        Length result2 =
                demonstrateAddition(
                        1.0,
                        Length.LengthUnit.YARDS,
                        3.0,
                        Length.LengthUnit.FEET);

        System.out.println(result2);

        Length result3 =
                demonstrateAddition(
                        5.0,
                        Length.LengthUnit.FEET,
                        -2.0,
                        Length.LengthUnit.FEET);

        System.out.println(result3);
    }
}