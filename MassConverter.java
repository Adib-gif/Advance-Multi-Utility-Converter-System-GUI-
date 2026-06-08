import java.util.*;
import javax.swing.*;

class MassConverter extends Converter {
    public void convert() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("KG: ");
            double kg = sc.nextDouble();

            System.out.println("Grams: " + (kg * 1000));
            System.out.println("Pounds: " + (kg * 2.20462));
        }
    }

    @Override
    public JPanel createPanel() {
        String[] fromUnits = {"Kilograms", "Grams", "Pounds", "Ounces"};
        String[] resultLabels = {"Kilograms", "Grams", "Pounds", "Ounces"};

        return GUI.buildPanel("Mass Converter", fromUnits, resultLabels, (value, fromIndex) -> {
            double[] results = new double[4];

            double grams;
            switch (fromIndex) {
                case 0: grams = value * 1000; break;
                case 1: grams = value; break;
                case 2: grams = value * 453.592; break;
                case 3: grams = value * 28.3495; break;
                default: grams = value;
            }

            results[0] = grams / 1000;              
            results[1] = grams;                      
            results[2] = grams / 453.592;            
            results[3] = grams / 28.3495;            

            return results;
        });
    }
}