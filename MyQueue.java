/**
 * Custom generic queue implementation using MyLinkedList internally
 * Drop-in replacement for java.util.Queue (FIFO - First In First Out)
 */
public class MyQueue<E> {
    private MyLinkedList<E> list;

    /**
     * Constructor: initializes empty queue
     */
    public MyQueue() {
        list = new MyLinkedList<>();
    }

    /**
     * Adds element to the end of the queue (enqueue)
     */
    public void add(E element) {
        list.add(element);
    }

    /**
     * Adds element to the end of the queue (enqueue)
     */
    public void offer(E element) {
        add(element);
    }

    /**
     * Removes and returns first element (dequeue)
     */
    public E remove() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return list.removeFirst();
    }

    /**
     * Removes and returns first element, returns null if empty
     */
    public E poll() {
        if (isEmpty()) {
            return null;
        }
        return list.removeFirst();
    }

    /**
     * Returns first element without removing
     */
    public E element() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return list.getFirst();
    }

    /**
     * Returns first element without removing, returns null if empty
     */
    public E peek() {
        if (isEmpty()) {
            return null;
        }
        return list.getFirst();
    }

    /**
     * Returns size of the queue
     */
    public int size() {
        return list.size();
    }

    /**
     * Checks if queue is empty
     */
    public boolean isEmpty() {
        return list.isEmpty();
    }

    /**
     * Clears the queue
     */
    public void clear() {
        list.clear();
    }

    /**
     * Checks if queue contains element
     */
    public boolean contains(Object o) {
        return list.contains(o);
    }

    /**
     * Removes first occurrence of element
     */
    public boolean remove(Object o) {
        return list.remove(o);
    }
}
