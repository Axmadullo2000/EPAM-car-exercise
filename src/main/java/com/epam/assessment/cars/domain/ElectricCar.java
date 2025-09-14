package com.epam.assessment.cars.domain;

public class ElectricCar extends Car {
    private int batteryLevel;

    public ElectricCar(ElectricModel model, String licensePlate) {
        super(model, licensePlate);
        this.batteryLevel = model.getBatteryCapacity();
    }

    public ElectricCar(String licensePlate, ElectricModel electricModel, int batteryLevel) {
        super(electricModel, licensePlate);
        this.batteryLevel = batteryLevel;
    }

    public int getBatteryLevel() {
        return this.batteryLevel;
    }


    @Override
    public void drive(int distance) {
        ElectricModel model = (ElectricModel) getModel();
        System.out.println("Simulating " + model.getManufacturer() + " " + model.getModelName() + " driving...");
        System.out.println("Driving for " + distance + " km");

        double energyPerKm = model.getEnergyConsumption() / 100.0;
        double totalConsumption = energyPerKm * distance;
        int newBatteryLevel = (int) Math.round(batteryLevel - totalConsumption);

        if (newBatteryLevel < 0) {
            throw new IllegalStateException("Battery level cannot be negative"); // Изменено на IllegalStateException
        }

        increaseDistanceDriven(distance);
        batteryLevel = newBatteryLevel;

        System.out.println("    Odometer: " + getDistanceDriven() + " km");
        System.out.println("    Consumption: " + (int) Math.round(totalConsumption) + " kWh");
        System.out.println("    Battery level: " + batteryLevel + " kWh");
    }

}
