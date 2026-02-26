package model;

public class ModelTest {
    public static void main(String[] args) {
        ConverterModel model = new ConverterModel();

        double result1 = model.convert(10, "Дюйм", "Фут");
        System.out.println("10 дюймов = " + result1 + " футов");

        double result2 = model.convert(100, "Фут", "Дюйм");
        System.out.println("100 футов = " + result2 + " дюймов");

        if (Math.abs(result1 - 0.8333) < 0.01) {
            System.out.println("✅ Тест 1 пройден!");
        } else {
            System.out.println("❌ Тест 1 не пройден!");
        }
    }
}
