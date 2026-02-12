import java.util.Scanner;

public class Main {

    static         Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        double balance = 0;
        String history = "";

        System.out.println("Hello\nWelcome to your bank!");
        while (true) {
            System.out.println("1 To view your balance");
            System.out.println("2 To make a deposit");
            System.out.println("3 To withdraw money");
            System.out.println("4 To see your history");
            System.out.println("5 Close the app");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a number!");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();

            if (choice < 1 || choice > 5) {
                System.out.println("Chose between 1 and 5");
                continue;
            }
            if (choice ==1 ) {
                System.out.printf("your balance is $%.2f%n", balance);
                if (!askToContinue(scanner)) break;
            }
            if (choice == 2 ) {
                System.out.println("How much do you want to deposit? ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Please enter a valid number!");
                    scanner.next();
                    continue;
                }
                double deposit = scanner.nextDouble();
                if (deposit <= 0 ){
                    System.out.println("You need a positive number!");
                } else {
                    balance += deposit;
                    history += "+ $" + deposit + " = $" + balance + "\n";
                    System.out.printf("your new balance is $%.2f%n", balance);
                    if (!askToContinue(scanner)) break;
                }
            }
            if (choice == 3 ) {
                System.out.println("How much do you want to withdraw? ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Please enter a valid number!");
                    scanner.next();
                    continue;
                }
                double withdrawal = Math.abs(scanner.nextDouble());
                if (withdrawal > balance){
                    System.out.println("You don't have enough money!");
                } else {
                    balance -= withdrawal;
                    history += "- $" + withdrawal + " = $" + balance + "\n";
                    System.out.printf("your new balance is $%.2f%n", balance);
                    if (!askToContinue(scanner)) break;
                }
            }
            if (choice == 4) {
                System.out.println("Here is your account history: ");
                System.out.println(history);
                if (!askToContinue(scanner)) break;

            }
            if (choice == 5) {
                break;
            }
        }
    }
    private static boolean askToContinue(Scanner scanner) {
        while (true) {
            System.out.println("Do you want to do something else? (Y / N)");
            String input = scanner.next().trim().toUpperCase();
            if (input.equals("Y")) {
                return true;
            } else if (input.equals("N")) {
                return false;
            } else {
                System.out.println("Please enter Y or N!");
            }
        }
    }
}