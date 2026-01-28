package model;

import java.io.InputStream;
import java.util.Properties;

public class DifficultyConfigLoader {

    private Properties properties = new Properties();

    public DifficultyConfigLoader() {
        try (InputStream input =
                getClass().getClassLoader()
                .getResourceAsStream("difficulty.properties")) {

            if (input == null) {
                throw new RuntimeException("Archivo difficulty.properties no encontrado");
            }
            properties.load(input);

        } catch (Exception e) {
            throw new RuntimeException("Error cargando configuración", e);
        }
    }

    public int getMin(Difficulty difficulty) {
        return parse(difficulty)[0];
    }

    public int getMax(Difficulty difficulty) {
        return parse(difficulty)[1];
    }

    private int[] parse(Difficulty difficulty) {
        String value = properties.getProperty(difficulty.name());
        String[] parts = value.split(",");
        return new int[] {
                Integer.parseInt(parts[0]),
                Integer.parseInt(parts[1])
        };
    }
}
