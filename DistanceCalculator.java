import java.util.*;
import javax.swing.*;

class DistanceCalculator extends Converter {

    public void convert() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("KM: ");
            double km = sc.nextDouble();

            System.out.println("Meters: " + convert(km));
            System.out.println("Miles: " + convert(km, 2));
        }
    }

    double convert(double km) {
        return km * 1000;
    }

    double convert(double km, int type) {
        if (type == 1) return km * 1000;
        else return km * 0.621371;
    }

    @Override
    public JPanel createPanel() {
        String[] fromUnits = {"Kilometers", "Meters", "Miles", "Feet"};
        String[] resultLabels = {"Kilometers", "Meters", "Miles", "Feet"};

        return GUI.buildPanel("Distance Converter", fromUnits, resultLabels, (value, fromIndex) -> {
            double[] results = new double[4];

            double meters;
            switch (fromIndex) {
                case 0: meters = value * 1000; break;
                case 1: meters = value; break;
                case 2: meters = value * 1609.344; break;
                case 3: meters = value * 0.3048; break;
                default: meters = value;
            }

            results[0] = meters / 1000;              
            results[1] = meters;                   
            results[2] = meters / 1609.344;      
            results[3] = meters / 0.3048;            

            return results;
        });
    }
}