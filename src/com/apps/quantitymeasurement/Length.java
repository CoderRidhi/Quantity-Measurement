package com.apps.quantitymeasurement;

public class Length {

    // Instance variables
    private double value;
    private LengthUnit unit;

    /**
     * Enum representing length units.
     * Base unit = Inches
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

    /**
     * Constructor
     *
     * @param value length value
     * @param unit length unit
     */
    public Length(double value, LengthUnit unit) {

        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException(
                    "Value must be finite");
        }

        if (unit == null) {
            throw new IllegalArgumentException(
                    "Unit cannot be null");
        }

        this.value = value;
        this.unit = unit;
    }

    /**
     * Convert this length to inches.
     *
     * @return value in inches
     */
    private double convertToBaseUnit() {

        double convertedValue =
                this.value *
                        this.unit.getConversionFactor();

        return Math.round(convertedValue * 100.0)
                / 100.0;
    }

    /**
     * Compare two Length objects.
     *
     * @param thatLength other length object
     * @return true if equal
     */
    private boolean compare(Length thatLength) {

        double difference = Math.abs(
                this.convertToBaseUnit()
                        - thatLength.convertToBaseUnit());

        return difference < 0.01;
    }

    /**
     * Convert this length into another unit.
     *
     * @param targetUnit target unit
     * @return converted Length object
     */
    public Length convertTo(LengthUnit targetUnit) {

        if (targetUnit == null) {
            throw new IllegalArgumentException(
                    "Target unit cannot be null");
        }

        // Convert current value to inches
        double baseValue = convertToBaseUnit();

        // Convert inches to target unit
        double convertedValue =
                baseValue /
                        targetUnit.getConversionFactor();

        // Round to 2 decimal places
        convertedValue =
                Math.round(convertedValue * 100.0)
                        / 100.0;

        return new Length(convertedValue, targetUnit);
    }

    /**
     * Override equals method.
     *
     * @param o object to compare
     * @return true if equal
     */
    @Override
    public boolean equals(Object o) {

        if (this == o) {
            return true;
        }

        if (o == null ||
                getClass() != o.getClass()) {
            return false;
        }

        Length thatLength = (Length) o;

        return compare(thatLength);
    }

    /**
     * Override toString method.
     *
     * @return formatted string
     */
    @Override
    public String toString() {

        return String.format(
                "%.2f %s",
                value,
                unit);
    }

    /**
     * Main method
     */
    public static void main(String[] args) {

        Length length1 =
                new Length(
                        1.0,
                        LengthUnit.FEET);

        Length converted =
                length1.convertTo(
                        LengthUnit.INCHES);

        System.out.println(converted);

        Length length2 =
                new Length(
                        2.54,
                        LengthUnit.CENTIMETERS);

        System.out.println(
                length2.convertTo(
                        LengthUnit.INCHES));
    }
}