package com.quantitymeasurement.repository;
import com.quantitymeasurement.repository.QuantityMeasurementCacheRepository;
import com.quantitymeasurement.model.QuantityMeasurementEntity;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class QuantityMeasurementRepositoryTest {

    @Test
    void shouldSaveMeasurementRecord() {

        QuantityMeasurementCacheRepository repository =
                new QuantityMeasurementCacheRepository();

        QuantityMeasurementEntity entity =
                new QuantityMeasurementEntity(
                        1,
                        "ADD",
                        "1 FEET",
                        "12 INCH",
                        "2 FEET");

        repository.save(entity);

        assertEquals(
                1,
                repository.findAll().size());
    }
}