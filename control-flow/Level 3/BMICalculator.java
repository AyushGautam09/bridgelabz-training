import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter weight (in kg): ");
        double weight = scanner.nextDouble();

        System.out.print("Enter height (in cm): ");
        double heightCm = scanner.nextDouble();

        double heightMeters = heightCm / 100.0;
        double bmi = weight / (heightMeters * heightMeters);

        String status;
        if (bmi < 18.5) {
            status = "Underweight";
        } else if (bmi < 25.0) {
            status = "Normal";
        } else if (bmi < 40.0) {
            status = "Overweight";
        } else {
            status = "Obese";
        }
        System.out.printf("BMI: %.2f kg/m^2", bmi);
        System.out.println("Status: " + status);
    }
}
