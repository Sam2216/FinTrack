import java.util.Scanner;

public class FinTrack {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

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
                case "2":
                case "3":
                case "4":
                    System.out.println("This action is coming next.");
                    break;
                default:
                    System.out.println("Choose a number from 0 to 4.");
            }
        }

        scanner.close();
        System.out.println("Goodbye!");
    }
}
