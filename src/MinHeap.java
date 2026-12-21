import java.util.Arrays;

public class MinHeap<T extends Comparable<T>> {
    Object[] elements = new Object[4];
    int size = 0;

    public void insert(T item) {
        if (size == elements.length)
            elements = Arrays.copyOf(elements, size * 2);

        int i = size++;
        while (i > 0) {
            int p = (i - 1) / 2;
            if (item.compareTo((T) elements[p]) >= 0)
                break;
            elements[i] = elements[p];
            i = p;
        }
        elements[i] = item;
    }

    public T peek() {
        return (T) elements[0];
    }
}
