import java.util.Scanner;
public class Main {
    public static void main(String [] args) {
        Scanner input = new Scanner(System.in);
        //test 1
//        String bookTitle;
//        String author;
//        int pages;
//        bookTitle = input.nextLine();
//        author = input.nextLine();
//        pages = input.nextInt(); // valid one
//        input.nextLine();
//        LibraryBook book1 = new LibraryBook(bookTitle, author, pages);
//        bookTitle = input.nextLine();
//        author = input.nextLine();
//        pages = input.nextInt(); // not valid
//        input.nextLine();
//        LibraryBook book2 = new LibraryBook(bookTitle, author, pages);
//        if (book1.isThick()) System.out.print("Book is Thick");
        //test 2
//        String location = "";
//        double reading = 0;
//        double arr[] = new double[5];
//        Sensor sensor = new Sensor(location, reading);
//        for (int i = 0; i < 5; i++) {
//            location = input.nextLine();
//            reading = input.nextDouble();
//            input.nextLine();
//            sensor.setMethod(reading);
//            sensor.setLocation(location);
//            arr[i] = sensor.getMethod();
//        }
//        double sum = 0.0;
//        for (int i = 0; i < 5; i++) {
//            sum += arr[i];
//        }
//        System.out.print(sum / 5);
        //test 3
//        int steps;
//        StepCounter user1 = new StepCounter();
//        StepCounter user2 = new StepCounter();
//        steps = input.nextInt();
//        user1.walk(steps);
//        steps = input.nextInt();
//        user2.walk(steps);
//        System.out.println(user1.getIndividualSteps());
//        System.out.println(user2.getIndividualSteps());
//        System.out.println(user1.getTotalStepsAllUsers());
        //test 4
        long r_time;
        long i_time;
        StopWatch watch = new StopWatch();
        MathTool math = new MathTool();
        watch.start();
        for (long i = 0; i < 1000000; i++) {math.factorialRecursive(20);}
        watch.stop();
        r_time = watch.getElapsedTime();
        watch.start();
        for (long i = 0; i < 1000000; i++) {math.factorialInterative(20);}
        watch.stop();
        i_time = watch.getElapsedTime();
        System.out.println(r_time);
        System.out.println(i_time);
    }
}