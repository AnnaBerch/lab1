package ru.maslihova.lab1.util;

public class InputValidator {

    public static final double MAX_ABS_VALUE = 1_000_000_000.0;

    public boolean isEmpty(String input) {
        return input == null || input.trim().isEmpty();
    }

    public boolean isNumeric(String input) {
        try {
            parse(input);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public boolean withinMaxValue(double value) {
        return !Double.isNaN(value) && !Double.isInfinite(value) && Math.abs(value) <= MAX_ABS_VALUE;
    }

    public String validate(String input) {
        if (isEmpty(input)) {
            return "Введите значение угла";
        }
        if (!isNumeric(input)) {
            return "Некорректное число";
        }
        if (!withinMaxValue(parse(input))) {
            return "Слишком большое значение";
        }
        return null;
    }

    public double parse(String input) {
        return Double.parseDouble(input.trim().replace(',', '.'));
    }
}
