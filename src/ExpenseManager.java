import java.time.LocalDate;
import java.util.*;

public class ExpenseManager {

    private List<Expense> expenses;
    private HashMap<String, Double> categoryTotal;
    private TreeMap<LocalDate, List<Expense>> dateMap;
    private PriorityQueue<Expense> maxHeap;
    private HashSet<Integer> expenseIds;

    public ExpenseManager() {
        expenses = new ArrayList<>();
        categoryTotal = new HashMap<>();
        dateMap = new TreeMap<>();
        maxHeap = new PriorityQueue<>(
                (e1, e2) -> Double.compare(e2.amount, e1.amount)
        );
        expenseIds = new HashSet<>();
    }

    public void addExpense(int id, double amount, String category,
                           LocalDate date, String description) {

        // Prevent duplicate ID
        if (expenseIds.contains(id)) {
            System.out.println("Expense with this ID already exists.");
            return;
        }

        Expense expense = new Expense(id, amount, category, date, description);

        // 1. Add to main list
        expenses.add(expense);

        // 2. Track ID
        expenseIds.add(id);

        // 3. Update category total
        categoryTotal.put(
                category,
                categoryTotal.getOrDefault(category, 0.0) + amount
        );

        // 4. Update date map
        dateMap.computeIfAbsent(date, k -> new ArrayList<>()).add(expense);

        // 5. Add to max heap
        maxHeap.add(expense);

        System.out.println("Expense added successfully!");
    }

    public void viewAllExpenses() {

        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }

        System.out.println("\n All Expenses:");
        for (Expense expense : expenses) {
            expense.display();
        }
    }


}

