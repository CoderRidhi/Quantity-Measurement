package com.apps.quantitymeasurement;

/**
 * Length class represents a quantity measurement with value and unit.
 * This class follows the DRY principle by handling all units in one class.
 */

public class Length {

    // Instance variables
    private double value;
    private LengthUnit unit;

    /**
     * Enum for supported length units
     * Base Unit = Inches
     */
    public enum LengthUnit {

        FEET(12.0),
        INCHES(1.0);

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
        return this.value * this.unit.getConversionFactor();
    }

    // Compare two Length objects
    public boolean compare(Length thatLength) {

        if (thatLength == null) {
            return false;
        }

        return Double.compare(
                this.convertToBaseUnit(),
                thatLength.convertToBaseUnit()
        ) == 0;
    }

    // Override equals() method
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

        Length other = (Length) obj;

        return this.compare(other);
    }

    // Override hashCode()
    @Override
    public int hashCode() {
        return Double.hashCode(convertToBaseUnit());
    }

    // Main method for standalone testing
    public static void main(String[] args) {

        Length length1 = new Length(1.0, LengthUnit.FEET);
        Length length2 = new Length(12.0, LengthUnit.INCHES);

        System.out.println(
                "Are lengths equal? " + length1.equals(length2));
    }
}