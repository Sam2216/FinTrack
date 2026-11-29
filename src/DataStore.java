import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class DataStore {
    private static final Path DIRECTORY = Path.of("data");
    private static final Path BUDGETS = DIRECTORY.resolve("budgets.tsv");
    private static final Path TRANSACTIONS =
        DIRECTORY.resolve("transactions.tsv");

    public static void load(
            Map<YearMonth, BigDecimal> budgets,
            List<Transaction> transactions) throws IOException {

        if (Files.exists(BUDGETS)) {
            int lineNumber = 0;

            for (String line : Files.readAllLines(
                    BUDGETS, StandardCharsets.UTF_8)) {
                lineNumber++;

                try {
                    String[] fields = line.split("\t", -1);

                    if (fields.length != 2) {
                        throw new IllegalArgumentException();
                    }

                    YearMonth month = YearMonth.parse(fields[0]);
                    BigDecimal amount = parseAmount(fields[1], true);
                    budgets.put(month, amount);
                } catch (RuntimeException e) {
                    throw new IOException(
                        "Invalid budget record on line " + lineNumber, e
                    );
                }
            }
        }

        if (Files.exists(TRANSACTIONS)) {
            int lineNumber = 0;

            for (String line : Files.readAllLines(
                    TRANSACTIONS, StandardCharsets.UTF_8)) {
                lineNumber++;

                try {
                    String[] fields = line.split("\t", -1);

                    if (fields.length != 4
                            || fields[2].isBlank()
                            || (!fields[3].equals("true")
                                && !fields[3].equals("false"))) {
                        throw new IllegalArgumentException();
                    }

                    transactions.add(new Transaction(
                        LocalDate.parse(fields[0]),
                        parseAmount(fields[1], false),
                        fields[2],
                        Boolean.parseBoolean(fields[3])
                    ));
                } catch (RuntimeException e) {
                    throw new IOException(
                        "Invalid transaction record on line "
                        + lineNumber, e
                    );
                }
            }
        }
    }

    public static void save(
            Map<YearMonth, BigDecimal> budgets,
            List<Transaction> transactions) throws IOException {

        Files.createDirectories(DIRECTORY);

        List<String> budgetLines = new ArrayList<>();

        for (YearMonth month : new java.util.TreeSet<>(budgets.keySet())) {
            budgetLines.add(
                month + "\t" + budgets.get(month).toPlainString()
            );
        }

        List<String> transactionLines = new ArrayList<>();

        for (Transaction transaction : transactions) {
            transactionLines.add(
                transaction.getDate() + "\t"
                + transaction.getAmount().toPlainString() + "\t"
                + transaction.getCategory() + "\t"
                + transaction.isIncome()
            );
        }

        Files.write(BUDGETS, budgetLines, StandardCharsets.UTF_8);
        Files.write(
            TRANSACTIONS, transactionLines, StandardCharsets.UTF_8
        );
    }

    private static BigDecimal parseAmount(
            String text, boolean allowZero) {
        BigDecimal amount = new BigDecimal(text);

        if (amount.scale() > 2
                || amount.signum() < 0
                || (!allowZero && amount.signum() == 0)) {
            throw new IllegalArgumentException("Invalid amount");
        }

        return amount;
    }
}
