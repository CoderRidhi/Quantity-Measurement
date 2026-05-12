package com.apps.quantitymeasurement;

/**
 * UC4 - Extended Unit Support
 *
 * This class supports:
 * Feet
 * Inches
 * Yards
 * Centimeters
 */

public class Length {

    // Instance variables
    private double value;
    private LengthUnit unit;

    /**
     * Enum to represent different length units
     * Base Unit = Inches
     */
    public enum LengthUnit {

        FEET(12.0),
        INCHES(1.0),
        YARDS(36.0),
        CENTIMETERS(0.393701);

        private final double conversionFactor;

        LengthUnit(double conversionFactor) {
            this.conversionFactor = conversionFactor;
        }

        public double getConversionFactor() {
            return conversionFactor;
        }
    }

    // Constructor
    public Length(double value, LengthUnit unit) {

        if (Double.isNaN(value)) {
            throw new IllegalArgumentException("Value must be numeric");
        }

        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }

        this.value = value;
        this.unit = unit;
    }

    // Convert to base unit (Inches)
    private double convertToBaseUnit() {

        double convertedValue =
                this.value * this.unit.getConversionFactor();

        // Round to 5 decimal places
        return Math.round(convertedValue * 100000.0) / 100000.0;
    }

    // Compare two Length objects
    public boolean compare(Length thatLength) {

        if (thatLength == null) {
            return false;
        }

        double difference = Math.abs(
            this.convertToBaseUnit()
            - thatLength.convertToBaseUnit()
        );
        return difference < 0.0001;
    }

    // Override equals method
    @Override
    public boolean equals(Object o) {

        // Same reference
        if (this == o) {
            return true;
        }

        // Null check
        if (o == null) {
            return false;
        }

        // Type check
        if (getClass() != o.getClass()) {
            return false;
        }

        Length thatLength = (Length) o;

        return this.compare(thatLength);
    }

    // Override hashCode
    @Override
    public int hashCode() {
        return Double.hashCode(convertToBaseUnit());
    }

    // Main method
    public static void main(String[] args) {

        Length length1 =
                new Length(1.0, LengthUnit.FEET);

        Length length2 =
                new Length(12.0, LengthUnit.INCHES);

        System.out.println(
                "Are lengths equal? "
                        + length1.equals(length2));

        Length length3 =
                new Length(1.0, LengthUnit.YARDS);

        Length length4 =
                new Length(36.0, LengthUnit.INCHES);

        System.out.println(
                "Are lengths equal? "
                        + length3.equals(length4));

        Length length5 =
                new Length(100.0, LengthUnit.CENTIMETERS);

        Length length6 =
                new Length(39.3701, LengthUnit.INCHES);

        System.out.println(
                "Are lengths equal? "
                        + length5.equals(length6));
    }
}