/**
 * Custom generic stack implementation using MyArrayList internally
 * Drop-in replacement for java.util.Stack (LIFO - Last In First Out)
 */
public class MyStack<E> {
    private MyArrayList<E> list;

    /**
     * Constructor: initializes empty stack
     */
    public MyStack() {
        list = new MyArrayList<>();
    }

    /**
     * Pushes element onto the stack
     */
    public E push(E element) {
        list.add(element);
        return element;
    }

    /**
     * Removes and returns top element
     */
    public E pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return list.remove(list.size() - 1);
    }

    /**
     * Returns top element without removing
     */
    public E peek() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return list.get(list.size() - 1);
    }

    /**
     * Checks if stack is empty
     */
    public boolean isEmpty() {
        return list.isEmpty();
    }

    /**
     * Returns size of the stack
     */
    public int size() {
        return list.size();
    }

    /**
     * Searches for element in the stack
     * Returns position from top (1-based), or -1 if not found
     */
    public int search(Object o) {
        for (int i = list.size() - 1; i >= 0; i--) {
            if ((o == null && list.get(i) == null) || (o != null && o.equals(list.get(i)))) {
                return list.size() - i;
            }
        }
        return -1;
    }

    /**
     * Clears the stack
     */
    public void clear() {
        list.clear();
    }

    /**
     * Checks if stack contains element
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
