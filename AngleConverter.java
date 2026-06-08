import java.util.*;
import javax.swing.*;

class AngleConverter extends Converter {
    public void convert() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Degree: ");
            double d = sc.nextDouble();

            System.out.println("Radian: " + (d * Math.PI / 180));
        }
    }

    @Override
    public JPanel createPanel() {
        String[] fromUnits = {"Degrees", "Radians", "Gradians", "Turns"};
        String[] resultLabels = {"Degrees", "Radians", "Gradians", "Turns"};

        return GUI.buildPanel("Angle Converter", fromUnits, resultLabels, (value, fromIndex) -> {
            double[] results = new double[4];

            double degrees;
            switch (fromIndex) {
                case 0: degrees = value; break;
                case 1: degrees = value * 180 / Math.PI; break;
                case 2: degrees = value * 0.9; break;
                case 3: degrees = value * 360; break;
                default: degrees = value;
            }

            results[0] = degrees;                    
            results[1] = degrees * Math.PI / 180;   
            results[2] = degrees / 0.9;              
            results[3] = degrees / 360;             

            return results;
        });
    }
}