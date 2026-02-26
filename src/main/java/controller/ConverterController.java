package controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import model.ConverterModel;

import java.net.URL;
import java.util.ResourceBundle;

public class ConverterController implements Initializable {

    @FXML private TextField inputField;
    @FXML private ComboBox<String> fromUnit;
    @FXML private ComboBox<String> toUnit;
    @FXML private Label resultLabel;

    private ConverterModel model;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        model = new ConverterModel();

        fromUnit.getItems().addAll(
                "Дюйм", "Фут",
                "Метр", "Сантиметр",
                "Пиксель", "Точка"
        );

        toUnit.getItems().addAll(
                "Дюйм", "Фут",
                "Метр", "Сантиметр",
                "Пиксель", "Точка"
        );

        fromUnit.getSelectionModel().select("Дюйм");
        toUnit.getSelectionModel().select("Фут");
    }

    @FXML
    private void handleConvert() {
        try {
            double value = Double.parseDouble(inputField.getText());
            double result = model.convert(value, fromUnit.getValue(), toUnit.getValue());

            resultLabel.setText("Результат: " + result);
        } catch (NumberFormatException e) {
            resultLabel.setText("Ошибка: введите число");
        }
    }
    @FXML private void handleSwap() {
        String from = fromUnit.getValue();
        String to = toUnit.getValue();
        fromUnit.setValue(to);
        toUnit.setValue(from);
    }
}
