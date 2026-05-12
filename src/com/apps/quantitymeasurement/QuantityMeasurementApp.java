package com.apps.quantitymeasurement;

public class QuantityMeasurementApp {

    // Generic method to demonstrate Length equality check
    public static boolean demonstrateLengthEquality(
            Length length1,
            Length length2) {

        return length1.equals(length2);
    }

    // Demonstrate Feet equality
    public static void demonstrateFeetEquality() {

        Length feet1 = new Length(1.0, Length.LengthUnit.FEET);
        Length feet2 = new Length(1.0, Length.LengthUnit.FEET);

        System.out.println("Input: Quantity(1.0, FEET) and Quantity(1.0, FEET)");
        System.out.println(
                "Output: Equal (" +
                        demonstrateLengthEquality(feet1, feet2) + ")");
    }

    // Demonstrate Inches equality
    public static void demonstrateInchesEquality() {

        Length inches1 = new Length(1.0, Length.LengthUnit.INCHES);
        Length inches2 = new Length(1.0, Length.LengthUnit.INCHES);

        System.out.println("Input: Quantity(1.0, INCHES) and Quantity(1.0, INCHES)");
        System.out.println(
                "Output: Equal (" +
                        demonstrateLengthEquality(inches1, inches2) + ")");
    }

    // Demonstrate Feet and Inches comparison
    public static void demonstrateFeetInchesComparison() {

        Length feet = new Length(1.0, Length.LengthUnit.FEET);
        Length inches = new Length(12.0, Length.LengthUnit.INCHES);

        System.out.println("Input: Quantity(1.0, FEET) and Quantity(12.0, INCHES)");
        System.out.println(
                "Output: Equal (" +
                        demonstrateLengthEquality(feet, inches) + ")");
    }

    // Main method
    public static void main(String[] args) {

        demonstrateFeetEquality();
        System.out.println();

        demonstrateInchesEquality();
        System.out.println();

        demonstrateFeetInchesComparison();
    }
}