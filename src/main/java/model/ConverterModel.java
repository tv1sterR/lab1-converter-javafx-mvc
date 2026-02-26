package model;

import java.util.HashMap;
import java.util.Map;

public class ConverterModel {

    private final Map<String, Double> units = new HashMap<>();

    public ConverterModel() {
        // Дюймы ↔ Футы
        units.put("Дюйм", 1.0);
        units.put("Фут", 12.0);

        // Метры ↔ Сантиметры
        units.put("Метр", 1.0);
        units.put("Сантиметр", 0.01);

        // Пиксели ↔ Точки
        units.put("Точка", 1.0);
        units.put("Пиксель", 0.75);
    }

    public double convert(double value, String from, String to) {
        double baseFrom = units.get(from);
        double baseTo = units.get(to);
        return value * (baseFrom / baseTo);
    }
}
