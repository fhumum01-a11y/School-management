import java.util.Scanner;

public class HelpDeskManager {

    private MyQueue<Request> requests = new MyQueue<>(); // queue to manage student requests
    private Scanner scanner = new Scanner(System.in);

    // Add request (student submits issue)
    public void addRequest(String studentNumber, String message) {
        Request req = new Request(studentNumber, message);
        requests.add(req);
        System.out.println("Request submitted successfully!");
    }

    // Process request (FIFO) // check if there are pending requests
    public void processRequest() {
        if (requests.isEmpty()) {
            System.out.println("No pending requests.");
            return;
        }

        Request req = requests.poll(); // retrieves and removes the head of the queue
        System.out.println("Processing request:");
        System.out.println(req);
    }

    // View all requests
    public void viewAllRequests() {
        if (requests.isEmpty()) {
            System.out.println("No requests in queue.");
            return;
        }

        System.out.println("Pending Requests:");
        for (Request r : requests) {
            System.out.println(r);
        }
    }

    public void showHelpDeskMenu() {
        char option = '\0';
        do {
            System.out.print(
                """
                    ===== Help Desk Menu =====
                    1. Submit a new request
                    2. Process next request
                    3. View pending requests
                    4. Return to main menu
                    Enter choice here :"""
            );

            String line = nextInputLine();
            if (line.isEmpty()) {
                System.out.println("Invalid input");
                continue;
            }
            option = line.charAt(0);

            switch (option) {
                case '1' -> {
                    System.out.print("Enter student number: ");
                    String studentNumber = nextInputLine();
                    System.out.print("Enter your request message: ");
                    String message = nextInputLine();
                    addRequest(studentNumber, message);
                }
                case '2' -> processRequest(); // process the next request in the q
                case '3' -> viewAllRequests();
                case '4' -> System.out.println("Returning to main menu...");
                default -> System.out.println("Invalid choice");
            }
        } while (option != '4');
    }

    private String nextInputLine() {
        String line = scanner.nextLine();
        if (line.isEmpty()) {
            line = scanner.nextLine();
        }
        return line.trim(); //trim() just do a clean up of the input
    }
}
    

