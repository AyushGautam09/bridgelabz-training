import java.util.Scanner;

public class TemperatureConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double celsius = input.nextDouble();
        double fahrenheitResult = (celsius * 9.0 / 5.0) + 32;

        System.out.println("The " + celsius + " Temperature in celsius is " + fahrenheitResult + " fahrenheit");

        input.close();
    }
}