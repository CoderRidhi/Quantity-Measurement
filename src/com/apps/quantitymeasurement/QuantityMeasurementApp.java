package com.apps.quantitymeasurement;

public class QuantityMeasurementApp {

    public static void main(String[] args) {

        // ==========================
        // LENGTH
        // ==========================

        Quantity<LengthUnit> feet =
                new Quantity<>(1,
                        LengthUnit.FEET);

        Quantity<LengthUnit> inches =
                new Quantity<>(12,
                        LengthUnit.INCHES);

        System.out.println("===== LENGTH =====");

        System.out.println(
                "Equality : "
                        + feet.equals(inches));

        System.out.println(
                "Addition : "
                        + feet.add(inches));

        System.out.println(
                "Subtraction : "
                        + new Quantity<>(2,
                        LengthUnit.FEET)
                        .subtract(inches));

        System.out.println(
                "Division : "
                        + new Quantity<>(2,
                        LengthUnit.FEET)
                        .divide(
                                new Quantity<>(1,
                                        LengthUnit.FEET)));

        // ==========================
        // WEIGHT
        // ==========================

        Quantity<WeightUnit> kilogram =
                new Quantity<>(1,
                        WeightUnit.KILOGRAM);

        Quantity<WeightUnit> gram =
                new Quantity<>(500,
                        WeightUnit.GRAM);

        System.out.println(
                "\n===== WEIGHT =====");

        System.out.println(
                "Addition : "
                        + kilogram.add(gram));

        System.out.println(
                "Subtraction : "
                        + kilogram.subtract(gram));

        System.out.println(
                "Division : "
                        + kilogram.divide(
                                new Quantity<>(500,
                                        WeightUnit.GRAM)));

        // ==========================
        // VOLUME
        // ==========================

        Quantity<VolumeUnit> litre =
                new Quantity<>(1,
                        VolumeUnit.LITRE);

        Quantity<VolumeUnit> milliLitre =
                new Quantity<>(500,
                        VolumeUnit.MILLILITRE);

        System.out.println(
                "\n===== VOLUME =====");

        System.out.println(
                "Addition : "
                        + litre.add(milliLitre));

        System.out.println(
                "Subtraction : "
                        + litre.subtract(milliLitre));

        System.out.println(
                "Division : "
                        + litre.divide(
                                new Quantity<>(500,
                                        VolumeUnit.MILLILITRE)));

        ////////////Temperature

        System.out.println(
                "\n===== TEMPERATURE =====");

        Quantity<TemperatureUnit> celsius =
                new Quantity<>(
                        0,
                        TemperatureUnit.CELSIUS);

        Quantity<TemperatureUnit> fahrenheit =
                new Quantity<>(
                        32,
                        TemperatureUnit.FAHRENHEIT);

        Quantity<TemperatureUnit> kelvin =
                new Quantity<>(
                        273.15,
                        TemperatureUnit.KELVIN);

        System.out.println(
                "0C == 32F : "
                        + celsius.equals(
                        fahrenheit));

        System.out.println(
                "0C == 273.15K : "
                        + celsius.equals(
                        kelvin));

        System.out.println(
                "100C -> F : "
                        + new Quantity<>(
                        100,
                        TemperatureUnit.CELSIUS)
                        .convertTo(
                                TemperatureUnit
                                        .FAHRENHEIT));

        System.out.println(
                "32F -> C : "
                        + new Quantity<>(
                        32,
                        TemperatureUnit.FAHRENHEIT)
                        .convertTo(
                                TemperatureUnit
                                        .CELSIUS));

        try {

        celsius.add(
                new Quantity<>(
                        10,
                        TemperatureUnit
                                .CELSIUS));

        } catch (Exception e) {

        System.out.println(
                e.getMessage());
        }
}
}