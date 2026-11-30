# FinTrack

A Java terminal application for tracking income, expenses, and monthly budgets. 

Unlisted YOUTUBE VIDEO: https://www.youtube.com/watch?v=3QxB6QLayA4

## The Problem

I sometimes spend more money than I intend to because I do not have a clear view of my spending. FinTrack helps me record financial activity, compare expenses against a monthly budget, and identify changes in spending between months.

## How It Works

FinTrack loads saved records when it starts and displays a numbered menu.

Users can:
- Set or update a monthly budget.
- Add an expense with a date, amount, and category.
- Add income with a date and amount.
- View monthly income, expenses, and remaining budget.
- Compare expense totals between two months.

Income does not automatically increase the spending budget. Remaining budget is calculated as monthly budget minus monthly expenses.

Records are saved when the user exits with option `0`. Missing data files are treated as a new account. Invalid saved records cause the program to stop loading without overwriting the files.

### System Diagram

![FinTrack system diagram](docs/system-diagram.png)

[Editable diagram source](docs/system-diagram.drawio)

## Tech Stack

- Java 11 or newer.
- `Scanner` for terminal input.
- `BigDecimal` for exact decimal money calculations.
- `LocalDate` and `YearMonth` for dates and months.
- Java collections for records held in memory.
- `java.nio.file` for local file storage.
- UTF-8 tab-separated text files.
- Git and GitHub for version control.

No third-party libraries, database, or external API are required.

## Setup and Run

Install a Java Development Kit (JDK) version 11 or newer and Git. The JDK must include both `java` and `javac`.

Check your installation:

```bash
java -version
javac -version
git --version
```

Clone the public repository:

```bash
git clone https://github.com/Sam2216/FinTrack.git
cd FinTrack
```

Compile:

```bash
javac -d out src/*.java
```

Run from the repository root:

```bash
java -cp out FinTrack
```

On Windows Command Prompt, if the wildcard compilation command fails, use:

```text
javac -d out src/FinTrack.java src/Transaction.java src/DataStore.java
```

### Menu

```text
1. Set monthly budget
2. Add expense
3. Add income
4. View monthly summary
5. Compare monthly spending
0. Exit
```

Enter months as `YYYY-MM` and transaction dates as `YYYY-MM-DD`.
Enter amounts without dollar signs or commas, with at most two decimal places.

Budgets can be zero or positive. Transactions must have positive amounts. Expense categories cannot be blank or contain tabs.

## Example

Starting with no saved records, enter these responses one at a time:

```text
1
2026-11
100.00
2
2026-11-29
125.50
Food
4
2026-11
```

The summary includes:

```text
Summary for 2026-11
Income: $0.00
Expenses: $125.50
Budget: $100.00
Remaining budget: $-25.50
Warning: You are over budget!
```

Choose option `5`, then enter `2026-11` and `2026-12`.

With no December expenses, the comparison includes:

```text
2026-11 expenses: $125.50
2026-12 expenses: $0.00
Change (second minus first): $-125.50
```

A positive change means the second month has more recorded spending; a negative change means less.

Enter `0` to save and exit. Restart the program and view the same month to confirm that records were reloaded.

## Project Structure

- `src/FinTrack.java` — terminal menu, validation, summaries, and comparisons.
- `src/Transaction.java` — one income or expense record.
- `src/DataStore.java` — loading and saving records.
- `docs/` — planning documents and diagram.
- `data/` — local financial records, created when saving.
- `out/` — compiled Java classes.

## Data and Limitations

- Budgets are stored in `data/budgets.tsv`.
- Transactions are stored in `data/transactions.tsv`.
- Personal data files and compiled classes are excluded from Git.
- Records are stored as plain text, without encryption.
- Use option `0` to save before closing the terminal.
- A month without recorded expenses has an expense total of zero.
- Transactions cannot currently be edited or deleted.
- Run only one copy at a time to avoid overwriting another session’s changes.
- Back up important records; saving the two files is not a single atomic operation.

## Roadmap

- [x] Create the terminal menu.
- [x] Set and update monthly budgets.
- [x] Record expenses and income.
- [x] Validate dates, amounts, and categories.
- [x] Display monthly summaries and overspending warnings.
- [x] Save and reload local records.
- [x] Add monthly spending comparisons from the Schedule quadrant.
- [ ] Add savings goals.
- [ ] Add category-specific budgets.
- [ ] Support editing and deleting transactions.

The monthly comparison feature was developed on `feature/monthly-comparison` and merged through pull request #1.

## Design Documents

- [Eisenhower Matrix](docs/eisenhower-matrix.md)
- [Matrix PDF](docs/eisenhower-matrix.pdf)
- [System Diagram](docs/system-diagram.png)

## Demo

Video walkthrough: link to be added after recording.
