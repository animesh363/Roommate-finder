package roomate;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String now = LocalDateTime.now().format(fmt);

        System.out.println("=====================================");
        System.out.println(" Welcome to Roomate Helper");
        System.out.println(" A tiny demo app that shows how to run a Java project");
        System.out.println("-------------------------------------");
        System.out.println("Start time: " + now);
        System.out.println();
        System.out.println("Quick actions:");
        System.out.println("  1) Show a friendly greeting");
        System.out.println("  2) Show runtime tips and run commands");
        System.out.println("  0) Exit");
        System.out.println("=====================================");

        Scanner in = new Scanner(System.in);
        while (true) {
            System.out.print("Choose option (0-2): ");
            String choice = in.nextLine().trim();
            if (choice.equals("0")) {
                System.out.println("Goodbye — thanks for trying Roomate Helper!");
                break;
            } else if (choice.equals("1")) {
                System.out.println("Hello — hope you have a productive day!");
            } else if (choice.equals("2")) {
                System.out.println("To build: mvn clean package");
                System.out.println("To run via Maven: mvn exec:java -Dexec.mainClass=\"roomate.App\"");
                System.out.println("To run compiled classes:");
                System.out.println("  javac -d out src/main/java/roomate/App.java && java -cp out roomate.App");
            } else {
                System.out.println("Invalid option. Enter 0, 1 or 2.");
            }
            System.out.println();
        }
        in.close();
    }
}
