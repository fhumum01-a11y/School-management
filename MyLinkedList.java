/**
 * Custom generic singly linked list implementation
 * Drop-in replacement for java.util.LinkedList
 */
public class MyLinkedList<E> {
    
    /**
     * Node class for the linked list
     */
    private class Node {
        E data;
        Node next;

        Node(E data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private int size;

    /**
     * Constructor: initializes empty linked list
     */
    public MyLinkedList() {
        head = null;
        size = 0;
    }

    /**
     * Adds element to the end of the list
     */
    public void add(E element) {
        Node newNode = new Node(element);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    /**
     * Adds element at specified index
     */
    public void add(int index, E element) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index out of bounds: " + index);
        }
        Node newNode = new Node(element);
        if (index == 0) {
            newNode.next = head;
            head = newNode;
        } else {
            Node current = head;
            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
        }
        size++;
    }

    /**
     * Gets element at specified index
     */
    public E get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of bounds: " + index);
        }
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    /**
     * Removes element at specified index
     */
    public E remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of bounds: " + index);
        }
        E removedData;
        if (index == 0) {
            removedData = head.data;
            head = head.next;
        } else {
            Node current = head;
            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }
            removedData = current.next.data;
            current.next = current.next.next;
        }
        size--;
        return removedData;
    }

    /**
     * Removes first occurrence of element
     */
    public boolean remove(Object o) {
        if (head == null) {
            return false;
        }
        if ((o == null && head.data == null) || (o != null && o.equals(head.data))) {
            head = head.next;
            size--;
            return true;
        }
        Node current = head;
        while (current.next != null) {
            if ((o == null && current.next.data == null) || (o != null && o.equals(current.next.data))) {
                current.next = current.next.next;
                size--;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    /**
     * Adds element to the front of the list
     */
    public void addFirst(E element) {
        Node newNode = new Node(element);
        newNode.next = head;
        head = newNode;
        size++;
    }

    /**
     * Adds element to the end of the list
     */
    public void addLast(E element) {
        add(element);
    }

    /**
     * Gets first element
     */
    public E getFirst() {
        if (head == null) {
            throw new RuntimeException("List is empty");
        }
        return head.data;
    }

    /**
     * Gets last element
     */
    public E getLast() {
        if (head == null) {
            throw new RuntimeException("List is empty");
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        return current.data;
    }

    /**
     * Removes and returns first element
     */
    public E removeFirst() {
        if (head == null) {
            throw new RuntimeException("List is empty");
        }
        E data = head.data;
        head = head.next;
        size--;
        return data;
    }

    /**
     * Removes and returns last element
     */
    public E removeLast() {
        if (head == null) {
            throw new RuntimeException("List is empty");
        }
        if (head.next == null) {
            E data = head.data;
            head = null;
            size--;
            return data;
        }
        Node current = head;
        while (current.next.next != null) {
            current = current.next;
        }
        E data = current.next.data;
        current.next = null;
        size--;
        return data;
    }

    /**
     * Checks if list contains element
     */
    public boolean contains(Object o) {
        Node current = head;
        while (current != null) {
            if ((o == null && current.data == null) || (o != null && o.equals(current.data))) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    /**
     * Returns size of the list
     */
    public int size() {
        return size;
    }

    /**
     * Checks if list is empty
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Clears the list
     */
    public void clear() {
        head = null;
        size = 0;
    }

    /**
     * Returns first element without removing
     */
    public E peek() {
        if (head == null) {
            return null;
        }
        return head.data;
    }

    /**
     * Returns and removes first element
     */
    public E poll() {
        if (head == null) {
            return null;
        }
        E data = head.data;
        head = head.next;
        size--;
        return data;
    }
}
