package org.apps.QuantityMeasurement.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "quantity_measurement_history")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuantityMeasurementEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // First Quantity

    @Column(nullable = false)
    private Double thisValue;

    @Column(nullable = false, length = 30)
    private String thisUnit;

    @Column(nullable = false, length = 30)
    private String thisMeasurementType;

    // Second Quantity

    @Column(nullable = false)
    private Double thatValue;

    @Column(nullable = false, length = 30)
    private String thatUnit;

    @Column(nullable = false, length = 30)
    private String thatMeasurementType;

    // Operation

    @Column(nullable = false, length = 30)
    private String operation;

    // Result

    private Double resultValue;

    @Column(length = 30)
    private String resultUnit;

    @Column(length = 30)
    private String resultMeasurementType;

    @Column(length = 255)
    private String resultString;

    // Error

    @Column(length = 255)
    private String errorMessage;

    @Column(nullable = false)
    private boolean isError = false;

    // Audit

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void onCreate() {

        createdAt = LocalDateTime.now();
    }

    public Double getThisValue() {
    return this.thisValue;
}

    public String getThisUnit() {
        return this.thisUnit;
    }

    public String getThisMeasurementType() {
        return this.thisMeasurementType;
    }

    public Double getThatValue() {
        return this.thatValue;
    }

    public String getThatUnit() {
        return this.thatUnit;
    }

    public String getThatMeasurementType() {
        return this.thatMeasurementType;
    }

    public String getOperation() {
        return this.operation;
    }

    public Double getResultValue() {
        return this.resultValue;
    }

    public String getResultUnit() {
        return this.resultUnit;
    }

    public String getResultMeasurementType() {
        return this.resultMeasurementType;
    }

    public String getResultString() {
        return this.resultString;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public boolean isError() {
        return this.isError;
    }   
}