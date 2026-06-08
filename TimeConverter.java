import java.util.*;
import javax.swing.*;

class TimeConverter extends Converter {
    public void convert() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Hours: ");
            double h = sc.nextDouble();

            System.out.println("Minutes: " + (h * 60));
            System.out.println("Seconds: " + (h * 3600));
        }
    }

    @Override
    public JPanel createPanel() {
        String[] fromUnits = {"Hours", "Minutes", "Seconds", "Days"};
        String[] resultLabels = {"Hours", "Minutes", "Seconds", "Days"};

        return GUI.buildPanel("Time Converter", fromUnits, resultLabels, (value, fromIndex) -> {
            double[] results = new double[4];

            double seconds;
            switch (fromIndex) {
                case 0: seconds = value * 3600; break;
                case 1: seconds = value * 60; break;
                case 2: seconds = value; break;
                case 3: seconds = value * 86400; break;
                default: seconds = value;
            }

            results[0] = seconds / 3600;             
            results[1] = seconds / 60;               
            results[2] = seconds;                   
            results[3] = seconds / 86400;           

            return results;
        });
    }
}