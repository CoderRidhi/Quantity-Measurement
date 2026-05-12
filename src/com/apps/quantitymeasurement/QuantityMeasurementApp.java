package com.apps.quantitymeasurement;

public class QuantityMeasurementApp {

    /**
     * Demonstrate equality.
     *
     * @param length1 first length
     * @param length2 second length
     * @return true if equal
     */
    public static boolean demonstrateLengthEquality(
            Length length1,
            Length length2) {

        if (length1.equals(length2)) {

            System.out.println(
                    "The two length measurements are equal.");

            return true;
        }

        System.out.println(
                "The two length measurements are not equal.");

        return false;
    }

    /**
     * Demonstrate comparison.
     *
     * @param value1 first value
     * @param unit1 first unit
     * @param value2 second value
     * @param unit2 second unit
     * @return true if equal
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
     * Demonstrate conversion.
     *
     * Method Overloading Version 1
     *
     * @param value value to convert
     * @param fromUnit source unit
     * @param toUnit target unit
     * @return converted Length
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
     * Demonstrate conversion.
     *
     * Method Overloading Version 2
     *
     * @param length existing length object
     * @param toUnit target unit
     * @return converted Length
     */
    public static Length demonstrateLengthConversion(
            Length length,
            Length.LengthUnit toUnit) {

        return length.convertTo(toUnit);
    }

    /**
     * Main method
     */
    public static void main(String[] args) {

        // Equality
        demonstrateLengthComparison(
                1.0,
                Length.LengthUnit.FEET,
                12.0,
                Length.LengthUnit.INCHES);

        // Yard conversion
        Length yard =
                demonstrateLengthConversion(
                        2.0,
                        Length.LengthUnit.YARDS,
                        Length.LengthUnit.INCHES);

        System.out.println(yard);

        // CM conversion
        Length cm =
                demonstrateLengthConversion(
                        2.54,
                        Length.LengthUnit.CENTIMETERS,
                        Length.LengthUnit.INCHES);

        System.out.println(cm);

        // Overloaded method
        Length length =
                new Length(
                        3.0,
                        Length.LengthUnit.FEET);

        Length converted =
                demonstrateLengthConversion(
                        length,
                        Length.LengthUnit.INCHES);

        System.out.println(converted);
    }
}