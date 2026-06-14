package ru.maslihova.lab1.model;

import java.util.LinkedHashMap;
import java.util.Map;

public class ConverterModel {

    private final Map<String, Double> coefficients = new LinkedHashMap<>();

    public ConverterModel() {
        for (AngleUnit unit : AngleUnit.values()) {
            coefficients.put(unit.getTitle(), unit.getRadiansPerUnit());
        }
    }

    public String[] getUnitTitles() {
        return coefficients.keySet().toArray(new String[0]);
    }

    public double convert(double value, String from, String to) {
        return toRadians(value, from) / coefficient(to);
    }

    public double toRadians(double value, String unit) {
        return value * coefficient(unit);
    }

    public double sine(double value, String unit) {
        return Math.sin(toRadians(value, unit));
    }

    public double cosine(double value, String unit) {
        return Math.cos(toRadians(value, unit));
    }

    private double coefficient(String unit) {
        Double c = coefficients.get(unit);
        if (c == null) {
            throw new IllegalArgumentException("Неизвестная единица: " + unit);
        }
        return c;
    }
}
