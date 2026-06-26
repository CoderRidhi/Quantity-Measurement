package com.quantitymeasurement.controller;

import com.quantitymeasurement.model.QuantityDTO;
import com.quantitymeasurement.repository.QuantityMeasurementCacheRepository;
import com.quantitymeasurement.service.QuantityMeasurementServiceImpl;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class QuantityMeasurementControllerTest {

    @Test
    void shouldCompareQuantities() {

        QuantityMeasurementController controller =
                new QuantityMeasurementController(
                        new QuantityMeasurementServiceImpl(
                                new QuantityMeasurementCacheRepository()));

        boolean result =
                controller.compareQuantities(
                        new QuantityDTO(10, "FEET"),
                        new QuantityDTO(10, "FEET"));

        assertTrue(result);
    }
}