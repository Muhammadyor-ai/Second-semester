import java.util.Scanner;
public class week2_2ndLab {
    public static void main() {
        Scanner keyboard = new Scanner(System.in);
        //p1
//        double p_c = 4.50, p_m = 3.00;
//        System.out.print("Cappuccino = ");
//        int n_c = keyboard.nextInt();
//        System.out.print("Muffin = ");
//        int n_m = keyboard.nextInt();
//        System.out.printf("Grand total = %.2f", (p_c * n_c + p_m * n_m)*1.08 + 5);
        //p2
//        System.out.print("Distance = ");
//        int distance = keyboard.nextInt();
//        double fuel = distance * 8.5 / 100;
//        double total = 12500 * fuel;
//        System.out.printf("Fuel Needed = %.2f Liters\n", fuel);
//        System.out.printf("Total Cost = %.2f UZS", total);
        //p3
//        int second = keyboard.nextInt();
//        System.out.print(second / 3600 + " hours, " + (second % 3600 / 60) + " minutes, " + (second - (second - (second % 3600 / 60))) + " seconds");
        //p4
//        System.out.print("Age = ");
//        int age = keyboard.nextInt();
//        System.out.print("Ticket Price = ");
//        if (age >= 0 && age <= 12) {
//            System.out.print("$7");
//        }
//        else if (age >= 13 && age <= 17) {
//            System.out.print("$10");
//        }
//        else if (age >= 18 && age <= 64) {
//            System.out.print("$15");
//        }
//        else if (age >= 65) {
//            System.out.print("$10");
//        }
        //p5
//        System.out.print("Current year = ");
//        int year = keyboard.nextInt();
//        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
//            System.out.print(year + " is a leap year");
//        }
//        else System.out.print(year + "is not a leap year");
        //p6
//        double weight = keyboard.nextDouble();
//        double price = 0.0;
//        if (weight <= 2) {
//            price = 5.00;
//        }
//        else if (weight > 2 && weight <= 10) {
//            price = 10.00;
//        }
//        else {
//            price = 10.00 + (weight - 10) * 2.00;
//        }
//        System.out.printf("Shipping Cost = $%.2f", price);
        //p7
//        int password = 0;
//        int counter = 0;
//        while (password != 1234 && counter < 3) {
//            password = keyboard.nextInt();
//            if (password != 1234 && counter < 2) {
//                System.out.println("Try again!");
//                counter++;
//            }
//            else if (password == 1234) {
//                System.out.print("Access Granted");
//                break;
//            }
//            else {
//                break;
//            }
//        }
//        if (counter == 2 && password != 1234) System.out.print("Account Locked");
        //p8
//        double population = keyboard.nextDouble();
//        double initial = population;
//        int counter = 0;
//        while (population <= 2 * initial) {
//            population = population * 1.05;
//            counter++;
//            System.out.println("Year " + counter + " = " + population);
//        }
        //p9
//        for (int i =1; i <= 50; i++) {
//            if (i % 3 == 0 && i % 5 != 0) System.out.print(" Fizz, ");
//            else if (i % 5 == 0 && i % 3 != 0) System.out.print(" Buzz, ");
//            else if (i % 15 == 0) System.out.print(" FizzBuzz, ");
//            else System.out.print(" " + i + ", ");
//        }
        //p10
//        System.out.print("Number of years = ");
//        int years = keyboard.nextInt();
//        double deposit = 1000;
//        for (int i = 1; i <= years; i++) {
//            deposit *= 1.05;
//            System.out.printf("Year %d = $%.2f%n", i,  deposit);
//        }
    }
}
