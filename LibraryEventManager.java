import java.util.HashMap;
import java.util.Scanner;



public class LibraryEventManager {
    private HashMap<String, Book> allBooks = new HashMap<>(); // ISBN -> Book for O(1) lookup
    private HashMap<Integer, MyArrayList<Book>> borrowedByStudent = new HashMap<>(); // Tracks borrowing without modifying Student.java
    private LibraryStack returnStack = new LibraryStack(); // Custom Stack
    private EventScheduler eventScheduler = new EventScheduler();
    private Scanner sc = new Scanner(System.in);
    
    
  
  public LibraryEventManager() {
        // Demo data for testing
        allBooks.put("001", new Book("001", "Data Structures & Algorithms", "Goodrich"));
        allBooks.put("002", new Book("002", "Introduction to Java", "Deitel"));
        allBooks.put("003", new Book("003", "Database Systems", "Elmasri"));
        allBooks.put("004", new Book("004", "Operating Systems", "Silberschatz"));
    }
    
    // ========== LIBRARY METHODS ==========
    
  public void borrowBook() {
        System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Book ISBN: ");
        String isbn = sc.nextLine();
        
        Book book = allBooks.get(isbn);
        if(book == null) {
            System.out.println(">> Book not found in library");
            return;
        }
        if(!book.isAvailable) {
            System.out.println(">> Book is already borrowed");
            return;
        }
        
        book.isAvailable = false;
        borrowedByStudent.putIfAbsent(studentId, new MyArrayList<>());
        borrowedByStudent.get(studentId).add(book);
        System.out.println(">> SUCCESS: Student " + studentId + " borrowed " + book.tittle);
    }
    
   
  public void returnBook() {
        System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Book ISBN to return: ");
        String isbn = sc.nextLine();
        
        MyArrayList<Book> studentBooks = borrowedByStudent.get(studentId);
        if(studentBooks == null || studentBooks.isEmpty()) {
            System.out.println(">> Student has no borrowed books");
            return;
        }
        
        Book toReturn = null;
        for(Book b : studentBooks) {
            if(b.isbn.equals(isbn)) {
                toReturn = b;
                break;
            }
        }
        
        if(toReturn != null) {
            studentBooks.remove(toReturn);
            returnStack.push(toReturn); // Push to Stack - LIFO for reshelving
        } else {
            System.out.println(">> Student didn't borrow this book");
        }
    }
    
    
  public void viewStudentBooks() {
        System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();
        MyArrayList<Book> books = borrowedByStudent.get(studentId);
        
        System.out.println("\n=== Books Borrowed by Student " + studentId + " ===");
        if(books == null || books.isEmpty()) {
            System.out.println("No books currently borrowed");
        } else {
            for(Book b : books) {
                System.out.println("- " + b);
            }
            System.out.println("Total borrowed: " + books.size());
        }
    }
    
    
  public void viewAllBooks() {
        System.out.println("\n=== All Library Books ===");
        for(Book b : allBooks.values()) {
            System.out.println(b);
        }
    }
    
    
  public void reshelveBook() {
        returnStack.pop(); // Remove most recent from stack
    }
    
    // Displays all books currently in the return stack
// These are books that were returned but not yet placed back on shelves
  public void showReturnStack() {
        returnStack.displayStack();
    }
    
    // Create event methods,allows a student to book a hall for an event
    
  public void bookEvent() {
       // consume newline
        sc.nextLine(); 
      // Ask user for booking date
        System.out.print("Enter date - YYYY-MM-DD: ");
        String date = sc.nextLine();
      // Ask user for booking time
        System.out.print("Enter time - HH:MM: ");
        String time = sc.nextLine();
      // Ask user which hall they want to use
        System.out.print("Enter hall name: ");
        String hall = sc.nextLine();
      // Ask user for event title or name
        System.out.print("Enter event name: ");
        String eventName = sc.nextLine();
      // ask user for student number
        System.out.print("Enter your Student ID: ");
        int studentId = sc.nextInt();

      // Send booking details to scheduler class
        eventScheduler.bookHall(date, time, hall, eventName, studentId);
    }
    
   // method used to display all booked events
  public void viewEvents() {
        eventScheduler.viewAllEvents();
    }
    
   // Main menu for library and event system
    
  public void runMenu() {
        int choice;
        do {
            // Print out menu heading
            System.out.println("\n========== GROUP 3: LIBRARY & EVENTS ==========");
            // Library options
            System.out.println("--- Library System ---");
            System.out.println("1. View All Books");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. View Student's Borrowed Books");
            System.out.println("5. Show Recently Returned Books - Stack");
            System.out.println("6. Reshelve Book - Pop from Stack");
            // Event options
            System.out.println("--- Event Scheduling ---");
            System.out.println("7. Book Campus Hall");
            System.out.println("8. View All Events");
            // Exit option
            System.out.println("0. Exit");
            // Ask user to choose option
            System.out.print("Enter choice: ");
            
            choice = sc.nextInt();

            // Run selected option
          switch(choice) {
                case 1: viewAllBooks(); break;
                case 2: borrowBook(); break;
                case 3: returnBook(); break;
                case 4: viewStudentBooks(); break;
                case 5: showReturnStack(); break;
                case 6: reshelveBook(); break;
                case 7: bookEvent(); break;
                case 8: viewEvents(); break;
                case 0: System.out.println("Exiting Group 3 module..."); break;
                default: System.out.println("Invalid choice");
            }
        } while(choice != 0);// Repeat menu until user exits
    }
    
   //program starts here
    
}
