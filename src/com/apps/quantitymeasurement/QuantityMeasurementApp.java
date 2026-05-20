package com.apps.quantitymeasurement;

public class QuantityMeasurementApp {

    public static void main(String[] args) {

        // Conversion
        Length feet =
                new Length(
                        1.0,
                        LengthUnit.FEET);

        System.out.println(
                feet.convertTo(
                        LengthUnit.INCHES));

        // Equality
        Length inches =
                new Length(
                        12.0,
                        LengthUnit.INCHES);

        System.out.println(
                feet.equals(inches));

        // Addition
        Length result =
                feet.add(
                        inches,
                        LengthUnit.FEET);

        System.out.println(result);

        // Yard addition
        Length yards =
                new Length(
                        1.0,
                        LengthUnit.YARDS);

        Length threeFeet =
                new Length(
                        3.0,
                        LengthUnit.FEET);

        System.out.println(
                yards.add(
                        threeFeet,
                        LengthUnit.YARDS));

        // Centimeter conversion
        Length cm =
                new Length(
                        2.54,
                        LengthUnit.CENTIMETERS);

        System.out.println(
                cm.convertTo(
                        LengthUnit.INCHES));
    }
}