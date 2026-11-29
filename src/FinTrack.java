import java.math.BigDecimal;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class FinTrack {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

Map<YearMonth, BigDecimal> budgets = new HashMap<>();
        
        while (running) {
            System.out.println("\nFinTrack");
            System.out.println("1. Set monthly budget");
            System.out.println("2. Add expense");
            System.out.println("3. Add income");
            System.out.println("4. View monthly summary");
            System.out.println("0. Exit");
            System.out.print("Choose an action: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "0":
                    running = false;
                    break;
                case "1":
    try {
        System.out.print("Month (YYYY-MM): ");
        YearMonth month = YearMonth.parse(scanner.nextLine().trim());

        System.out.print("Budget amount (example: 500.00): ");
        BigDecimal amount = new BigDecimal(scanner.nextLine().trim());

        if (amount.signum() < 0 || amount.scale() > 2) {
            System.out.println(
                "Use a nonnegative amount with at most two decimal places."
            );
            break;
        }

        budgets.put(month, amount);
        System.out.println(
            "Budget for " + month + ": $" + amount.setScale(2)
        );
    } catch (DateTimeParseException | NumberFormatException e) {
        System.out.println("Invalid month or amount. Please try again.");
    }
    break;
case "2":
case "3":
case "4":
    System.out.println("This action is coming next.");
    break;
            }
        }

        scanner.close();
        System.out.println("Goodbye!");
    }
}
