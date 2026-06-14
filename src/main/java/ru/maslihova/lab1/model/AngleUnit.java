package ru.maslihova.lab1.model;

public enum AngleUnit {

    DEGREES("Градусы", Math.PI / 180.0),
    RADIANS("Радианы", 1.0),
    GRADIANS("Грады", Math.PI / 200.0);

    private final String title;
    private final double radiansPerUnit;

    AngleUnit(String title, double radiansPerUnit) {
        this.title = title;
        this.radiansPerUnit = radiansPerUnit;
    }

    public String getTitle() {
        return title;
    }

    public double getRadiansPerUnit() {
        return radiansPerUnit;
    }
}
