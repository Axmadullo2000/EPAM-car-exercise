package com.epam.assessment.cars.domain;

public class RegularModel extends Model {
    private int engineDisplacement;
    private double fuelConsumption;

    public RegularModel(String manufacturer, String modelName, int power, int engineDisplacement, double fuelConsumption) {
        super(manufacturer, modelName, power);
        this.engineDisplacement = engineDisplacement;
        this.fuelConsumption = fuelConsumption;
    }

    public int getEngineDisplacement() {
        return engineDisplacement;
    }

    public double getFuelConsumption() {
        return fuelConsumption;
    }

    @Override
    public String toString() {
        return "RegularModel{manufacturer='%s', modelName='%s', power=%d, engineDisplacement=%d, fuelConsumption=%.1f}".formatted(super.getManufacturer(), super.getModelName(), super.getPower(), engineDisplacement, fuelConsumption);
    }
}
