import java.util.Scanner;

public class TriangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter base (in inches): ");
        double base = input.nextDouble();

        System.out.print("Enter height (in inches): ");
        double height = input.nextDouble();

        double areaSqInches = 0.5 * base * height;
        double areaSqCm = areaSqInches * 2.54 * 2.54;

        System.out.println(
            "The area of the triangle is " + areaSqInches +
            " sq in and " + areaSqCm + " sq cm"
        );
        input.close();
    }
}