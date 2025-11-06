package com.unitconverter.converterapp.controllers;

import com.unitconverter.converterapp.models.*;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class MainController {
    @FXML
    private TextField inputField;
    @FXML
    private ComboBox<Unit> fromUnitBox;
    @FXML
    private TextArea resultArea;

    @FXML
    public void initialize() {
        fromUnitBox.setItems(FXCollections.observableArrayList(UnitRegistry.getAllUnits()));
        fromUnitBox.getSelectionModel().selectFirst();
        inputField.textProperty().addListener((obs, oldVal, newVal) -> updateResult());
        fromUnitBox.setOnAction(e -> updateResult());
        updateResult();
    }

    private void updateResult() {
        resultArea.clear();
        String text = inputField.getText();
        Unit fromUnit = fromUnitBox.getValue();
        double value;
        try {
            value = Double.parseDouble(text);
        } catch (Exception e) {
            resultArea.setText("Введите число");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (Unit u : UnitRegistry.getAllUnits()) {
            double converted = fromUnit.convertTo(u, value);
            sb.append(String.format("%.4f %s = %.4f %s%n", value, fromUnit.getName(), converted, u.getName()));
        }
        resultArea.setText(sb.toString());
    }
}
