/**
 * Custom generic dynamic array implementation
 * Drop-in replacement for java.util.ArrayList
 */
public class MyArrayList<E> {
    private Object[] data;
    private int size;
    private static final int INITIAL_CAPACITY = 10;

    /**
     * Constructor: initializes with default capacity
     */
    public MyArrayList() {
        data = new Object[INITIAL_CAPACITY];
        size = 0;
    }

    /**
     * Constructor: initializes with specified capacity
     */
    public MyArrayList(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Capacity must be non-negative");
        }
        data = new Object[Math.max(capacity, INITIAL_CAPACITY)];
        size = 0;
    }

    /**
     * Adds element to the end of the list
     */
    public void add(E element) {
        if (size == data.length) {
            resize();
        }
        data[size++] = element;
    }

    /**
     * Adds element at specified index
     */
    public void add(int index, E element) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index out of bounds: " + index);
        }
        if (size == data.length) {
            resize();
        }
        System.arraycopy(data, index, data, index + 1, size - index);
        data[index] = element;
        size++;
    }

    /**
     * Gets element at specified index
     */
    public E get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of bounds: " + index);
        }
        return (E) data[index];
    }

    /**
     * Removes element at specified index
     */
    public E remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of bounds: " + index);
        }
        E element = (E) data[index];
        System.arraycopy(data, index + 1, data, index, size - index - 1);
        data[--size] = null;
        return element;
    }

    /**
     * Removes first occurrence of element
     */
    public boolean remove(Object o) {
        for (int i = 0; i < size; i++) {
            if ((o == null && data[i] == null) || (o != null && o.equals(data[i]))) {
                remove(i);
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if list contains element
     */
    public boolean contains(Object o) {
        for (int i = 0; i < size; i++) {
            if ((o == null && data[i] == null) || (o != null && o.equals(data[i]))) {
                return true;
            }
        }
        return false;
    }

    /**
     * Returns index of first occurrence of element
     */
    public int indexOf(Object o) {
        for (int i = 0; i < size; i++) {
            if ((o == null && data[i] == null) || (o != null && o.equals(data[i]))) {
                return i;
            }
        }
        return -1;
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
        for (int i = 0; i < size; i++) {
            data[i] = null;
        }
        size = 0;
    }

    /**
     * Sets element at specified index
     */
    public E set(int index, E element) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of bounds: " + index);
        }
        E oldElement = (E) data[index];
        data[index] = element;
        return oldElement;
    }

    /**
     * Resizes the internal array to double capacity
     */
    private void resize() {
        Object[] newData = new Object[data.length * 2];
        System.arraycopy(data, 0, newData, 0, size);
        data = newData;
    }
}
