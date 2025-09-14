package com.epam.assessment.cars.domain;

public abstract class Car {
    private Model model;
    private String licensePlate;
    private int distanceDriven;

    public Car(Model model, String licensePlate) {
        this.model = model;
        this.licensePlate = licensePlate;
    }

    public Model getModel() {
        return model;
    }

    public int getDistanceDriven() {
        return distanceDriven;
    }

    protected void increaseDistanceDriven(int distance) {
        if (distance < 0) {
            throw new IllegalArgumentException("Distance cannot be negative");
        }

        this.distanceDriven += distance;
    }

    public abstract void drive(int distance);
}
