package ru.maslihova.lab1.controller;

import java.net.URL;
import java.util.Locale;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ru.maslihova.lab1.model.AngleUnit;
import ru.maslihova.lab1.model.ConverterModel;
import ru.maslihova.lab1.util.InputValidator;

public class ConverterController implements Initializable {

    private final ConverterModel model = new ConverterModel();
    private final InputValidator validator = new InputValidator();

    @FXML private TextField valueField;
    @FXML private ComboBox<String> fromBox;
    @FXML private ComboBox<String> toBox;
    @FXML private Label resultLabel;
    @FXML private Label sinLabel;
    @FXML private Label cosLabel;
    @FXML private Label errorLabel;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        String[] units = model.getUnitTitles();
        fromBox.getItems().setAll(units);
        toBox.getItems().setAll(units);
        fromBox.getSelectionModel().select(AngleUnit.DEGREES.getTitle());
        toBox.getSelectionModel().select(AngleUnit.RADIANS.getTitle());
        clearOutput();
    }

    @FXML
    private void handleConvert() {
        String error = validator.validate(valueField.getText());
        if (error != null) {
            errorLabel.setText(error);
            clearOutput();
            return;
        }

        double value = validator.parse(valueField.getText());
        String from = fromBox.getValue();
        String to = toBox.getValue();

        errorLabel.setText("");
        resultLabel.setText(format(model.convert(value, from, to)) + " " + to.toLowerCase());
        sinLabel.setText("sin = " + format(model.sine(value, from)));
        cosLabel.setText("cos = " + format(model.cosine(value, from)));
    }

    private void clearOutput() {
        resultLabel.setText("—");
        sinLabel.setText("sin = —");
        cosLabel.setText("cos = —");
    }

    private String format(double v) {
        if (v == Math.rint(v) && !Double.isInfinite(v)) {
            return String.valueOf((long) v);
        }
        return String.format(Locale.US, "%.6f", v).replaceAll("0+$", "").replaceAll("\\.$", "");
    }
}
