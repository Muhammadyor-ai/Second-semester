package problem1;

import java.util.Scanner;
public class SafeCalculator {
    public static void main(String [] args) {
        Scanner input = new Scanner(System.in);
        while (true) {
            try {
                System.out.println("Enter first number or write exit: ");
                String s1 = input.nextLine();
                if (s1.equals("exit")) {
                    System.out.println("Have a nice day!");
                    break;
                }
                int i1 = Integer.parseInt(s1);
                System.out.println("Enter second number: ");
                String s2 = input.nextLine();
                int i2 = Integer.parseInt(s2);
                double result = (double)(i1) / i2;
                System.out.println("It's division is equal to " + result);
            } catch (ArithmeticException a) {
                System.out.println("Division by zero is impossible");
            } catch (NumberFormatException n) {
                System.out.println("Enter a valid integer!");
            }
        }
    }
}