package com.epam.assessment.cars;

import com.epam.assessment.cars.domain.ElectricCar;
import com.epam.assessment.cars.domain.ElectricModel;
import com.epam.assessment.cars.domain.Model;
import com.epam.assessment.cars.logic.ModelsCollection;

import java.util.Optional;


public class Application {
    public static void main(String[] args) {
        Application application = new Application();
        System.out.println("Loading models from CSV file...");
        application.load("src/main/resources/models.csv");
        application.queryModel();
        application.teslaDrive();
    }

    private final ModelsCollection modelsCollection = new ModelsCollection();

    private void queryModel() {
        System.out.println("Querying electric models with battery capacity larger than 60 kWh");
        modelsCollection.getElectricModelsByBatteryCapacity(60)
                .forEach(System.out::println);
    }

    public void load(String filePath) {
        modelsCollection.readFromFile(filePath);
    }

    public void teslaDrive() {
        System.out.println("Simulating Tesla Model 3 RWD driving...");

        Optional<Model> optionalModel = modelsCollection.getModel("Tesla", "Model 3 RWD");

        if (optionalModel.isPresent() && optionalModel.get() instanceof ElectricModel electricModel) {
            ElectricCar car = new ElectricCar(electricModel, "XYZ-123");
            car.drive(100);
            car.drive(150);
        }
    }
}
