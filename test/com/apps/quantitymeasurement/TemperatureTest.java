package com.apps.quantitymeasurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TemperatureTest {

    @Test
    public void givenZeroCelsiusAndThirtyTwoFahrenheit_ShouldBeEqual() {

        Quantity<TemperatureUnit> celsius =
                new Quantity<>(
                        0,
                        TemperatureUnit.CELSIUS);

        Quantity<TemperatureUnit> fahrenheit =
                new Quantity<>(
                        32,
                        TemperatureUnit.FAHRENHEIT);

        assertEquals(celsius, fahrenheit);
    }

    @Test
    public void givenZeroCelsiusAndTwoSeventyThreePointOneFiveKelvin_ShouldBeEqual() {

        Quantity<TemperatureUnit> celsius =
                new Quantity<>(
                        0,
                        TemperatureUnit.CELSIUS);

        Quantity<TemperatureUnit> kelvin =
                new Quantity<>(
                        273.15,
                        TemperatureUnit.KELVIN);

        assertEquals(celsius, kelvin);
    }

    @Test
    public void givenHundredCelsius_WhenConvertedToFahrenheit_ShouldReturnTwoHundredTwelve() {

        Quantity<TemperatureUnit> celsius =
                new Quantity<>(
                        100,
                        TemperatureUnit.CELSIUS);

        Quantity<TemperatureUnit> expected =
                new Quantity<>(
                        212,
                        TemperatureUnit.FAHRENHEIT);

        assertEquals(
                expected,
                celsius.convertTo(
                        TemperatureUnit.FAHRENHEIT));
    }

    @Test
    public void givenThirtyTwoFahrenheit_WhenConvertedToCelsius_ShouldReturnZero() {

        Quantity<TemperatureUnit> fahrenheit =
                new Quantity<>(
                        32,
                        TemperatureUnit.FAHRENHEIT);

        Quantity<TemperatureUnit> expected =
                new Quantity<>(
                        0,
                        TemperatureUnit.CELSIUS);

        assertEquals(
                expected,
                fahrenheit.convertTo(
                        TemperatureUnit.CELSIUS));
    }

    @Test
    public void givenKelvin_WhenConvertedToCelsius_ShouldReturnZero() {

        Quantity<TemperatureUnit> kelvin =
                new Quantity<>(
                        273.15,
                        TemperatureUnit.KELVIN);

        Quantity<TemperatureUnit> expected =
                new Quantity<>(
                        0,
                        TemperatureUnit.CELSIUS);

        assertEquals(
                expected,
                kelvin.convertTo(
                        TemperatureUnit.CELSIUS));
    }

    @Test
    public void givenTemperature_WhenAdded_ShouldThrowException() {

        Quantity<TemperatureUnit> first =
                new Quantity<>(
                        10,
                        TemperatureUnit.CELSIUS);

        Quantity<TemperatureUnit> second =
                new Quantity<>(
                        20,
                        TemperatureUnit.CELSIUS);

        assertThrows(
                UnsupportedOperationException.class,
                () -> first.add(second));
    }

    @Test
    public void givenTemperature_WhenSubtracted_ShouldThrowException() {

        Quantity<TemperatureUnit> first =
                new Quantity<>(
                        20,
                        TemperatureUnit.CELSIUS);

        Quantity<TemperatureUnit> second =
                new Quantity<>(
                        10,
                        TemperatureUnit.CELSIUS);

        assertThrows(
                UnsupportedOperationException.class,
                () -> first.subtract(second));
    }

    @Test
    public void givenTemperature_WhenDivided_ShouldThrowException() {

        Quantity<TemperatureUnit> first =
                new Quantity<>(
                        20,
                        TemperatureUnit.CELSIUS);

        Quantity<TemperatureUnit> second =
                new Quantity<>(
                        10,
                        TemperatureUnit.CELSIUS);

        assertThrows(
                UnsupportedOperationException.class,
                () -> first.divide(second));
    }

    @Test
    public void givenDifferentTemperatures_ShouldNotBeEqual() {

        Quantity<TemperatureUnit> first =
                new Quantity<>(
                        10,
                        TemperatureUnit.CELSIUS);

        Quantity<TemperatureUnit> second =
                new Quantity<>(
                        20,
                        TemperatureUnit.CELSIUS);

        assertNotEquals(first, second);
    }

    @Test
    public void givenSameKelvinTemperatures_ShouldBeEqual() {

        Quantity<TemperatureUnit> first =
                new Quantity<>(
                        300,
                        TemperatureUnit.KELVIN);

        Quantity<TemperatureUnit> second =
                new Quantity<>(
                        300,
                        TemperatureUnit.KELVIN);

        assertEquals(first, second);
    }
}