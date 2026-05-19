// 1. Definition of the Book object // Marvish : i moved it to the Book class





// 3. The LibraryStack implementation
public class LibraryStack {

    // 2. The Node for the LinkedList structure
    class BookNode {
        Book book;
        BookNode next;

        BookNode(Book book) {
            this.book = book;
            this.next = null; 
        }
    }


    private BookNode top;
    private int size = 0;

    // Push: O(1) - Add returned book to top of stack
    public void push(Book book) {
        if (book == null) return; // Null check to prevent crashes

        BookNode newNode = new BookNode(book);
        newNode.next = top;
        top = newNode;
        
        book.isAvailable = true; // Business logic: book is now back in stock
        size++;
        System.out.println(">> Returned: " + book.tittle + " added to reshelve stack");
    }

    // Pop: O(1) - Remove most recent return for reshelving
    public Book pop() {
        if (isEmpty()) {
            System.out.println(">> No books to reshelve");
            return null;
        }
        
        Book book = top.book;
        top = top.next;
        size--;
        
        System.out.println(">> Reshelving: " + book.tittle);
        return book;
    }

    // Peek: O(1) - Check top without removing
    public Book peek() {
        if (isEmpty()) {
            System.out.println(">> Return stack is empty");
            return null;
        }
        return top.book;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int getSize() {
        return size;
    }

    public void displayStack() {
        System.out.println("\n=== Recently Returned Books - LIFO Stack ===");
        if (isEmpty()) {
            System.out.println("Stack empty - all books reshelved");
            return;
        }

        BookNode temp = top;
        int pos = 1;
        while (temp != null) {
            System.out.println(pos + ". " + temp.book);
            temp = temp.next;
            pos++;
        }
        System.out.println("Total in stack: " + size);
    }
}