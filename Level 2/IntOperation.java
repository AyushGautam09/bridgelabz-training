import java.util.Scanner;

public class IntOperation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();

        int op1 = a + b * c;     // b * c runs first, then + a
        int op2 = a * b + c;     // a * b runs first, then + c
        int op3 = c + a / b;     // integer division a / b runs first, then + c
        int op4 = a % b + c;     // remainder a % b runs first, then + c

        System.out.println("The results of Int Operations are " + op1 + ", " + op2 +
                ", " + op3 + ", and " + op4);

        input.close();
    }
}