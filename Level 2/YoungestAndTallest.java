import java.util.Scanner;

public class YoungestAndTallest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] names = { "Amar", "Akbar", "Anthony" };
        int[] ages = new int[3];
        double[] heights = new double[3];

        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter " + names[i] + "'s age: ");
            ages[i] = scanner.nextInt();
            System.out.print("Enter " + names[i] + "'s height: ");
            heights[i] = scanner.nextDouble();
        }

        int minAge = ages[0];
        double maxHeight = heights[0];

        for (int i = 1; i < names.length; i++) {
            if (ages[i] < minAge) {
                minAge = ages[i];
            }
            if (heights[i] > maxHeight) {
                maxHeight = heights[i];
            }
        }

        System.out.print("Youngest friend(s): ");
        for (int i = 0; i < names.length; i++) {
            if (ages[i] == minAge) {
                System.out.print(names[i] + " ");
            }
        }
        System.out.println("(age " + minAge + ")");

        System.out.print("Tallest friend(s): ");
        for (int i = 0; i < names.length; i++) {
            if (heights[i] == maxHeight) {
                System.out.print(names[i] + " ");
            }
        }
        System.out.println("(height " + maxHeight + ")");

    }
}
