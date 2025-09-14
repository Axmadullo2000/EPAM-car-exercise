package com.epam.assessment.cars.domain;

public class ElectricModel extends Model {
    private int batteryCapacity;
    private int energyConsumption;

    public ElectricModel(String manufacturer, String modelName, int power, int batteryCapacity, int energyConsumption) {
        super(manufacturer, modelName, power);
        this.batteryCapacity = batteryCapacity;
        this.energyConsumption = energyConsumption;
    }

    public int getBatteryCapacity() {
        return batteryCapacity;
    }

    public int getEnergyConsumption() {
        return energyConsumption;
    }

    @Override
    public String toString() {
        return "ElectricModel{manufacturer='%s', modelName='%s', power=%d, batteryCapacity=%d, energyConsumption=%d}"
                .formatted(super.getManufacturer(), super.getModelName(), super.getPower(), batteryCapacity, energyConsumption);
    }
}