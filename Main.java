package Activity;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LogManager manager = new LogManager();

        while (true) {
            System.out.println("\n1.Add Log 2.GetByAccount 3.Recent 4.Suspicious 5.ByAction 6.Exit");
            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> {
                    System.out.print("Account: ");
                    String acc = sc.next();

                    System.out.print("Action: ");
                    ActionType type = ActionType.valueOf(sc.next().toUpperCase());

                    System.out.print("Amount: ");
                    double amt = sc.nextDouble();

                    System.out.print("Status: ");
                    Status status = Status.valueOf(sc.next().toUpperCase());

                    manager.addLog(new LogEntry(acc, type, amt, status));
                    System.out.println("Log added.");
                }

                case 2 -> {
                    System.out.print("Account: ");
                    manager.getLogsByAccount(sc.next())
                            .forEach(System.out::println);
                }

                case 3 -> {
                    System.out.print("N: ");
                    manager.getRecentLogs(sc.nextInt())
                            .forEach(System.out::println);
                }

                case 4 -> manager.detectSuspicious()
                        .forEach(System.out::println);

                case 5 -> {
                    System.out.print("Action: ");
                    manager.searchByAction(
                            ActionType.valueOf(sc.next().toUpperCase())
                    ).forEach(System.out::println);
                }

                case 6 -> {
                    System.out.println("Exit");
                    return;
                }
            }
        }
    }
}
