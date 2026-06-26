package com.quantitymeasurement.service;

import com.quantitymeasurement.model.QuantityDTO;
import com.quantitymeasurement.repository.QuantityMeasurementCacheRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementServiceTest {

    @Test
    void shouldAddQuantities() {

        QuantityMeasurementServiceImpl service =
                new QuantityMeasurementServiceImpl(
                        new QuantityMeasurementCacheRepository());

        QuantityDTO first =
                new QuantityDTO(10, "FEET");

        QuantityDTO second =
                new QuantityDTO(5, "FEET");

        QuantityDTO result =
                service.addQuantities(
                        first,
                        second);

        assertEquals(
                15,
                result.getValue());
    }

    @Test
    void shouldCompareQuantities() {

        QuantityMeasurementServiceImpl service =
                new QuantityMeasurementServiceImpl(
                        new QuantityMeasurementCacheRepository());

        boolean result =
                service.compareQuantities(
                        new QuantityDTO(10, "FEET"),
                        new QuantityDTO(10, "FEET"));

        assertTrue(result);
    }
}