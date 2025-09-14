package com.epam.assessment.cars.logic;

import com.epam.assessment.cars.domain.ElectricModel;
import com.epam.assessment.cars.domain.Model;
import com.epam.assessment.cars.domain.RegularModel;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;


public class ModelParser {
    public static List<Model> parsingData(Path path) {
        List<Model> result = new ArrayList<>();

        try {
            List<String> lines = Files.readAllLines(path);
            for (String line : lines) {
                String[] data = line.split(",");

                if (data.length != 6) {
                    throw new IllegalArgumentException("Invalid number of parameters. Expected 6, received: " + data.length);
                }

                String type = data[0];

                switch (type) {
                    case "Regular" -> result.add(new RegularModel(
                                data[1],
                                data[2],
                                Integer.parseInt(data[3]),
                                Integer.parseInt(data[4]),
                                Double.parseDouble(data[5])
                        ));
                    case "Electric" -> result.add(new ElectricModel(
                                data[1],
                                data[2],
                                Integer.parseInt(data[3]),
                                Integer.parseInt(data[4]),
                                Integer.parseInt(data[5])
                        ));
                    default -> throw new IllegalArgumentException("Unknown type: " + type);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Error occurred while reading file: " + path, e);
        }
        return result;
    }

    public static Model parse(String line) {
        String[] data = line.split(",");

        // Сначала проверяем тип
        String type = data[0];
        if (!type.equals("Regular") && !type.equals("Electric")) {
            throw new IllegalArgumentException("Unknown type: " + type);
        }

        // Затем проверяем количество параметров
        if (data.length != 6) {
            throw new IllegalArgumentException("Invalid number of parameters. Expected 6, received: " + data.length);
        }

        try {
            return switch (type) {
                case "Regular" -> new RegularModel(
                        data[1],
                        data[2],
                        Integer.parseInt(data[3]),
                        Integer.parseInt(data[4]),
                        Double.parseDouble(data[5])
                );
                case "Electric" -> new ElectricModel(
                        data[1],
                        data[2],
                        Integer.parseInt(data[3]),
                        Integer.parseInt(data[4]),
                        Integer.parseInt(data[5])
                );
                default -> throw new IllegalArgumentException("Unknown type: " + type);
            };
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format in parameters", e);
        }
    }

}
