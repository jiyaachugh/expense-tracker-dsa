import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager();

        while (true) {

            System.out.println("\n====== EXPENSE TRACKER ======");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Expense ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline

                    System.out.print("Enter Amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();

                    System.out.println("Select Category:");
                    System.out.println("1. Food");
                    System.out.println("2. Travel");
                    System.out.println("3. Rent");
                    System.out.println("4. Education");
                    System.out.println("5. Health");
                    System.out.println("6. Other");

                    System.out.print("Enter choice: ");
                    int catChoice = sc.nextInt();
                    sc.nextLine();

                    String category;

                    switch (catChoice) {
                        case 1: category = "Food"; break;
                        case 2: category = "Travel"; break;
                        case 3: category = "Rent"; break;
                        case 4: category = "Education"; break;
                        case 5: category = "Health"; break;
                        case 6: category = "Other"; break;
                        default:
                            System.out.println("Invalid category. Setting as Other.");
                            category = "Other";
                    }


                    System.out.print("Enter Day: ");
                    int day = sc.nextInt();

                    System.out.print("Enter Month: ");
                    int month = sc.nextInt();

                    System.out.print("Enter Year: ");
                    int year = sc.nextInt();
                    sc.nextLine();

                    LocalDate date = LocalDate.of(year, month, day);


                    System.out.print("Enter Description: ");
                    String description = sc.nextLine();

                    manager.addExpense(id, amount, category, date, description);
                    break;


                case 2:
                    manager.viewAllExpenses();
                    break;

                case 3:
                    System.out.println("Exiting Expense Tracker. Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
