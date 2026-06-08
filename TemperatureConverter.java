import java.util.*;
import javax.swing.*;

class TemperatureConverter extends Converter {

    public void convert() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter Celsius: ");
            double c = sc.nextDouble();

            System.out.println("F: " + (c * 9/5 + 32));
            System.out.println("K: " + (c + 273.15));
        }
    }

    @Override
    public JPanel createPanel() {
        String[] fromUnits = {"Celsius", "Fahrenheit", "Kelvin"};
        String[] resultLabels = {"Celsius", "Fahrenheit", "Kelvin"};

        return GUI.buildPanel("Temperature Converter", fromUnits, resultLabels, (value, fromIndex) -> {
            double[] results = new double[3];

            double celsius;
            switch (fromIndex) {
                case 0: celsius = value; break;
                case 1: celsius = (value - 32) * 5 / 9; break;
                case 2: celsius = value - 273.15; break;
                default: celsius = value;
            }

            results[0] = celsius;                    
            results[1] = celsius * 9 / 5 + 32;      
            results[2] = celsius + 273.15;           

            return results;
        });
    }
}