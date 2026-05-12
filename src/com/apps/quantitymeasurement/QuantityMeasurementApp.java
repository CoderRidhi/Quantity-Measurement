package com.apps.quantitymeasurement;

public class QuantityMeasurementApp {

    /*
     * QuantityMeasurementApp - UC2: Inches measurement equality
     *
     * This class is responsible for checking the equality of two numerical values
     * measured in feet and inches in the Quantity Measurement Application.
     */

    // Inner class to represent Feet measurement
    public static class Feet {
        private final double value;

        public Feet(double value) {
            if (Double.isNaN(value)) {
                throw new IllegalArgumentException("Feet value must be numeric");
            }
            this.value = value;
        }

        public double getValue() {
            return value;
        }

        @Override
        public boolean equals(Object obj) {

            // Same reference check
            if (this == obj) {
                return true;
            }

            // Null check
            if (obj == null) {
                return false;
            }

            // Type check
            if (getClass() != obj.getClass()) {
                return false;
            }

            Feet other = (Feet) obj;

            // Floating-point comparison
            return Double.compare(this.value, other.value) == 0;
        }
    }

    // Inner class to represent Inches measurement
    public static class Inches {
        private final double value;

        public Inches(double value) {
            if (Double.isNaN(value)) {
                throw new IllegalArgumentException("Inches value must be numeric");
            }
            this.value = value;
        }

        public double getValue() {
            return value;
        }

        @Override
        public boolean equals(Object obj) {

            // Same reference check
            if (this == obj) {
                return true;
            }

            // Null check
            if (obj == null) {
                return false;
            }

            // Type check
            if (getClass() != obj.getClass()) {
                return false;
            }

            Inches other = (Inches) obj;

            // Floating-point comparison
            return Double.compare(this.value, other.value) == 0;
        }
    }

    // Static method to demonstrate Feet equality check
    public static void demonstrateFeetEquality() {

        Feet feet1 = new Feet(1.0);
        Feet feet2 = new Feet(1.0);

        System.out.println("Input: 1.0 ft and 1.0 ft");
        System.out.println("Output: Equal (" + feet1.equals(feet2) + ")");
    }

    // Static method to demonstrate Inches equality check
    public static void demonstrateInchesEquality() {

        Inches inch1 = new Inches(1.0);
        Inches inch2 = new Inches(1.0);

        System.out.println("Input: 1.0 inch and 1.0 inch");
        System.out.println("Output: Equal (" + inch1.equals(inch2) + ")");
    }

    // Main method
    public static void main(String[] args) {

        demonstrateFeetEquality();
        System.out.println();

        demonstrateInchesEquality();
    }
}