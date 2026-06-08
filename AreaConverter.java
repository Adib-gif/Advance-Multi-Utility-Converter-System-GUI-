import java.util.*;
import javax.swing.*;

class AreaConverter extends Converter {
    public void convert() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Square Meter: ");
            double m = sc.nextDouble();

            System.out.println("Square Feet: " + (m * 10.7639));
        }
    }

    @Override
    public JPanel createPanel() {
        String[] fromUnits = {"Square Meters", "Square Feet", "Square Kilometers", "Square Miles"};
        String[] resultLabels = {"Square Meters", "Square Feet", "Square Kilometers", "Square Miles"};

        return GUI.buildPanel("Area Converter", fromUnits, resultLabels, (value, fromIndex) -> {
            double[] results = new double[4];

            double sqMeters;
            switch (fromIndex) {
                case 0: sqMeters = value; break;
                case 1: sqMeters = value / 10.7639; break;
                case 2: sqMeters = value * 1000000; break;
                case 3: sqMeters = value * 2589988; break;
                default: sqMeters = value;
            }

            results[0] = sqMeters;                   
            results[1] = sqMeters * 10.7639;         
            results[2] = sqMeters / 1000000;         
            results[3] = sqMeters / 2589988;         

            return results;
        });
    }
}