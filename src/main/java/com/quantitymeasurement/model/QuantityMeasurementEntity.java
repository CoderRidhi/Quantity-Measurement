package com.quantitymeasurement.model;

public class QuantityMeasurementEntity {

    private long id;
    private String operation;
    private String firstQuantity;
    private String secondQuantity;
    private String result;

    public QuantityMeasurementEntity(
            long id,
            String operation,
            String firstQuantity,
            String secondQuantity,
            String result) {

        this.id = id;
        this.operation = operation;
        this.firstQuantity = firstQuantity;
        this.secondQuantity = secondQuantity;
        this.result = result;
    }

    public long getId() {
        return id;
    }

    public String getOperation() {
        return operation;
    }

    public String getFirstQuantity() {
        return firstQuantity;
    }

    public String getSecondQuantity() {
        return secondQuantity;
    }

    public String getResult() {
        return result;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public void setFirstQuantity(String firstQuantity) {
        this.firstQuantity = firstQuantity;
    }

    public void setSecondQuantity(String secondQuantity) {
        this.secondQuantity = secondQuantity;
    }

    public void setResult(String result) {
        this.result = result;
    }

    @Override
    public String toString() {
        return "QuantityMeasurementEntity{" +
                "id=" + id +
                ", operation='" + operation + '\'' +
                ", firstQuantity='" + firstQuantity + '\'' +
                ", secondQuantity='" + secondQuantity + '\'' +
                ", result='" + result + '\'' +
                '}';
    }
}