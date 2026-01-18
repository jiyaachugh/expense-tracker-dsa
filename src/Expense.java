import java.time.LocalDate;
public class Expense {
    int id;
    double amount;
    String category;
    LocalDate date;
    String description;

    // Constructor
    public Expense(int id, double amount, String category, LocalDate date, String description) {
        this.id = id;
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.description = description;
    }

    // Display expense
    public void display() {
        System.out.println("ID: " + id + ", Amount: ₹" + amount + ", Category: " + category + ", Date: " + date + ", Note: " + description
        );
    }
}

