package com.epam.assessment.cars.domain;

public class Model implements Comparable<Model> {
    private String manufacturer;
    private String modelName;
    private int power;

    @Override
    public int compareTo(Model other) {
        int manufacturerComparison = this.manufacturer.compareTo(other.manufacturer);
        if (manufacturerComparison != 0) {
            return manufacturerComparison;
        }
 
        return this.modelName.compareTo(other.modelName);
    }

    public Model(String manufacturer, String modelName, int power) {
        this.manufacturer = manufacturer;
        this.modelName = modelName;
        this.power = power;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public String getModelName() {
        return modelName;
    }

    public int getPower() {
        return power;
    }

    @Override
    public String toString() {
        return "Model{manufacturer=%s, modelName=%s, power=%d".formatted(manufacturer, modelName, power);
    }

}
