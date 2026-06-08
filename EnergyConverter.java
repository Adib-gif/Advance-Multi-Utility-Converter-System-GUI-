import java.util.*;
import javax.swing.*;

class EnergyConverter extends Converter {
    public void convert() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Joule: ");
            double j = sc.nextDouble();

            System.out.println("Calorie: " + (j * 0.239006));
        }
    }

    @Override
    public JPanel createPanel() {
        String[] fromUnits = {"Joules", "Calories", "Kilowatt-hours", "BTU"};
        String[] resultLabels = {"Joules", "Calories", "Kilowatt-hours", "BTU"};

        return GUI.buildPanel("Energy Converter", fromUnits, resultLabels, (value, fromIndex) -> {
            double[] results = new double[4];

            double joules;
            switch (fromIndex) {
                case 0: joules = value; break;
                case 1: joules = value * 4.184; break;
                case 2: joules = value * 3600000; break;
                case 3: joules = value * 1055.06; break;
                default: joules = value;
            }

            results[0] = joules;                     
            results[1] = joules / 4.184;             
            results[2] = joules / 3600000;       
            results[3] = joules / 1055.06;          

            return results;
        });
    }
}