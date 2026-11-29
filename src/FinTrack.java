import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.io.IOException;

public class FinTrack {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        Map<YearMonth, BigDecimal> budgets = new HashMap<>();
        List<Transaction> transactions = new ArrayList<>();

        try {
            DataStore.load(budgets, transactions);
        } catch (IOException e) {
            System.out.println("Could not load records: " + e.getMessage());
            System.out.println("Saved files were left unchanged.");
            scanner.close();
            return;
        }

        while (running) {
            System.out.println("\nFinTrack");
            System.out.println("1. Set monthly budget");
            System.out.println("2. Add expense");
            System.out.println("3. Add income");
            System.out.println("4. View monthly summary");
            System.out.println("5. Compare monthly spending");
            System.out.println("0. Exit");
            System.out.print("Choose an action: ");

            if (!scanner.hasNextLine()) {
                break;
            }

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "0":
                    running = false;
                    break;

                case "1":
                    try {
                        System.out.print("Month (YYYY-MM): ");
                        YearMonth month =
                            YearMonth.parse(scanner.nextLine().trim());

                        System.out.print(
                            "Budget amount (example: 500.00): "
                        );
                        BigDecimal amount =
                            new BigDecimal(scanner.nextLine().trim());

                        if (amount.signum() < 0 || amount.scale() > 2) {
                            System.out.println(
                                "Use a nonnegative amount with "
                                + "at most two decimal places."
                            );
                            break;
                        }

                        budgets.put(month, amount);

                        System.out.println(
                            "Budget for " + month + ": $"
                            + amount.setScale(2)
                        );
                    } catch (DateTimeParseException
                             | NumberFormatException e) {
                        System.out.println(
                            "Invalid month or amount. Please try again."
                        );
                    }
                    break;

                case "2":
                case "3":
                    try {
                        boolean income = choice.equals("3");

                        System.out.print("Date (YYYY-MM-DD): ");
                        LocalDate date =
                            LocalDate.parse(scanner.nextLine().trim());

                        System.out.print("Amount (example: 25.50): ");
                        BigDecimal amount =
                            new BigDecimal(scanner.nextLine().trim());

                        if (amount.signum() <= 0 || amount.scale() > 2) {
                            System.out.println(
                                "Use a positive amount with "
                                + "at most two decimal places."
                            );
                            break;
                        }

                        String category = "Income";

                        if (!income) {
                            System.out.print("Category (example: Food): ");
                            category = scanner.nextLine().trim();

                            
                            if (category.isEmpty()
                                    || category.contains("\t")) {
                                System.out.println(
                                    "Category cannot be empty "
                                    + "or contain tabs."
                                );
                                break;
                            }
                        }

                        transactions.add(
                            new Transaction(date, amount, category, income)
                        );

                        System.out.println(
                            income ? "Income added." : "Expense added."
                        );
                    } catch (DateTimeParseException
                             | NumberFormatException e) {
                        System.out.println(
                            "Invalid date or amount. Please try again."
                        );
                    }
                    break;

                case "4":
                    try {
                        System.out.print("Month (YYYY-MM): ");
                        YearMonth month =
                            YearMonth.parse(scanner.nextLine().trim());

                        BigDecimal totalIncome = BigDecimal.ZERO;
                        BigDecimal totalExpenses = BigDecimal.ZERO;

                        for (Transaction transaction : transactions) {
                            if (!YearMonth.from(transaction.getDate())
                                    .equals(month)) {
                                continue;
                            }

                            if (transaction.isIncome()) {
                                totalIncome = totalIncome.add(
                                    transaction.getAmount()
                                );
                            } else {
                                totalExpenses = totalExpenses.add(
                                    transaction.getAmount()
                                );
                            }
                        }

                        System.out.println("\nSummary for " + month);
                        System.out.println(
                            "Income: $" + totalIncome.setScale(2)
                        );
                        System.out.println(
                            "Expenses: $" + totalExpenses.setScale(2)
                        );

                        BigDecimal budget = budgets.get(month);

                        if (budget == null) {
                            System.out.println(
                                "No budget set for this month."
                            );
                        } else {
                            
                            BigDecimal remaining =
                                budget.subtract(totalExpenses);

                            System.out.println(
                                "Budget: $" + budget.setScale(2)
                            );
                            System.out.println(
                                "Remaining budget: $"
                                + remaining.setScale(2)
                            );

                            if (remaining.signum() < 0) {
                                System.out.println(
                                    "Warning: You are over budget!"
                                );
                            }
                        }
                    } catch (DateTimeParseException e) {
                        System.out.println(
                            "Invalid month. Use YYYY-MM."
                        );
                    }
                    break;


                case "5":
                    try {
                        System.out.print("First month (YYYY-MM): ");
                        YearMonth first =
                            YearMonth.parse(scanner.nextLine().trim());

                        System.out.print("Second month (YYYY-MM): ");
                        YearMonth second =
                            YearMonth.parse(scanner.nextLine().trim());

                        if (first.equals(second)) {
                            System.out.println(
                                "Choose two different months."
                            );
                            break;
                        }

                        BigDecimal firstTotal = BigDecimal.ZERO;
                        BigDecimal secondTotal = BigDecimal.ZERO;

                        for (Transaction transaction : transactions) {
                            if (transaction.isIncome()) {
                                continue;
                            }

                            YearMonth month =
                                YearMonth.from(transaction.getDate());

                            if (month.equals(first)) {
                                firstTotal = firstTotal.add(
                                    transaction.getAmount()
                                );
                            } else if (month.equals(second)) {
                                secondTotal = secondTotal.add(
                                    transaction.getAmount()
                                );
                            }
                        }

                        System.out.println(
                            first + " expenses: $"
                            + firstTotal.setScale(2)
                        );
                        System.out.println(
                            second + " expenses: $"
                            + secondTotal.setScale(2)
                        );

                        BigDecimal difference =
                            secondTotal.subtract(firstTotal);

                        System.out.println(
                            "Change (second minus first): $"
                            + difference.setScale(2)
                        );
                        System.out.println(
                            "Positive means more spending; "
                            + "negative means less."
                        );
                    } catch (DateTimeParseException e) {
                        System.out.println(
                            "Invalid month. Use YYYY-MM."
                        );
                    }
                    break;
                    
                default:
                    System.out.println(
                        "Choose a number from 0 to 5."
                    );
                    break;
            }
        }

 boolean saved = false;

        while (!saved) {
            try {
                DataStore.save(budgets, transactions);
                saved = true;
                System.out.println("Records saved.");
            } catch (IOException e) {
                System.out.println(
                    "Could not save records: " + e.getMessage()
                );
                System.out.print(
                    "Press Enter to retry, or type discard to exit "
                    + "without saving: "
                );

                if (!scanner.hasNextLine()
                        || scanner.nextLine().trim()
                            .equalsIgnoreCase("discard")) {
                    System.out.println("Changes were not saved.");
                    break;
                }
            }
        }
        
        scanner.close();
        System.out.println("Goodbye!");
    }
}
