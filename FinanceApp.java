import java.util.Scanner;

public class FinanceApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Personal Finance CLI Tool ===");

        while (running) {
            System.out.println("\n1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Export Monthly Report");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter amount: ");
                    double amt = scanner.nextDouble();
                    scanner.nextLine(); 
                    System.out.print("Enter category: ");
                    String cat = scanner.nextLine();
                    System.out.print("Enter description: ");
                    String desc = scanner.nextLine();

                    // Instantiating your Domain Model
                    Expense newExpense = new Expense(amt, desc, cat);
                    
                    System.out.println("Expense added: " + newExpense.getDescription());
                    break;
                case 2:
                    System.out.println("Displaying all expenses...");
                    break;
                case 3:
                    System.out.println("Exporting report...");
                    break;
                case 4:
                    running = false;
                    System.out.println("Exiting. Happy budgeting!");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }
}