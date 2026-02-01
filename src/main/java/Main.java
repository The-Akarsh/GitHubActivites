import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String username = getUserName(args);

        GitHubService service = new GitHubService();
        try {
            System.out.println("Fetching activity for: " + username + "...");

            // 3. Ask the service for data
            GitHubEvent[] events = service.fetchEvents(username);

            // 4. Display the result
            if (events == null || events.length == 0) {
                System.out.println(Output.YELLOW + "User found, but no recent activity." + Output.RESET);
            } else {
                Output.printEvent(events);
            }

        } catch (IllegalArgumentException e) {
            // Handled "User not found"
            System.err.println(Output.RED + "Error: " + e.getMessage() + Output.RESET);
        } catch (RuntimeException e) {
            // Handled "Rate limit"
            System.err.println(Output.YELLOW + "Error: " + e.getMessage() + Output.RESET);
        } catch (Exception e) {
            // Handled Network errors
            System.err.println(Output.RED + "System Error: " + e.getMessage() + Output.RESET);
        }
    }

    /**
     * Helper method to handle user input logic.
     * Checks command line args first, then falls back to interactive input.
     */
    private static String getUserName(String[] args) {
        if (args.length > 0) {
            return args[0];
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("--- GitHub Activity CLI ---");

        while (true) {
            System.out.print("Enter GitHub username: ");
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input; // Don't close scanner here if you plan to use it again, but for this app it's fine.
            }
            System.out.println(Output.RED + "Username cannot be empty." + Output.RESET);
        }
    }
}