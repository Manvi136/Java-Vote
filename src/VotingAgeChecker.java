import java.util.Scanner;

public class VotingAgeChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Voting Age Checker ===");
        System.out.print("Enter your age: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid input. Please enter a valid number.");
            return;
        }

        int age = sc.nextInt();

        if (age < 0) {
            System.out.println("Invalid age. Age cannot be negative.");
        } else if (age >= 18) {
            System.out.println("You are eligible to vote!");
        } else {
            System.out.println("You are not eligible to vote yet.");
        }

        sc.close();
    }
}
