import java.math.BigDecimal;
import java.time.LocalDate;

public class Transaction {
    private final LocalDate date;
    private final BigDecimal amount;
    private final String category;
    private final boolean income;

    public Transaction(LocalDate date, BigDecimal amount,
                       String category, boolean income) {
        this.date = date;
        this.amount = amount;
        this.category = category;
        this.income = income;
    }

    public LocalDate getDate() {
        return date;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public boolean isIncome() {
        return income;
    }
}
