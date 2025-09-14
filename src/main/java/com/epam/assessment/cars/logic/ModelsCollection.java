package com.epam.assessment.cars.logic;

import com.epam.assessment.cars.domain.ElectricModel;
import com.epam.assessment.cars.domain.Model;

import java.nio.file.Path;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class ModelsCollection {
    private List<Model> models;

    public ModelsCollection() {
        this.models = new ArrayList<>();
    }

    public void readFromFile(String filePath) {
        try {
            List<Model> parsedModels = ModelParser.parsingData(Path.of(filePath));

            models.addAll(parsedModels);

        } catch (RuntimeException e) {
            throw new RuntimeException("Error occurred while reading file: " + filePath);
        }
    }

    public Optional<Model> getModel(String manufacturer, String modelName) {
        return models
                .stream()
                .filter(item -> item.getManufacturer().equals(manufacturer))
                .filter(item -> item.getModelName().equals(modelName))
                .findFirst();
    }


    public List<ElectricModel> getElectricModelsByBatteryCapacity(int batteryCapacityLimit ) {
        return models.stream()
                .filter(model -> model instanceof ElectricModel)  // фильтруем только электрические модели
                .map(model -> (ElectricModel) model)
                .filter(electricModel -> electricModel.getBatteryCapacity() >= batteryCapacityLimit)
                .sorted()
                .toList();
    }

}
