import java.util.StringJoiner;

public class OMasyvas<T> {
    private final T[] elements;

    @SuppressWarnings("unchecked")
    public OMasyvas(int size) {
        if (size < 0) {
            throw new NegativeArraySizeException("Array size cannot be negative");
        }
        elements = (T[]) new Object[size];
    }

    public void set(int index, T value) throws Exception {
        checkIndex(index);
        elements[index] = value;
    }

    public T get(int index) throws Exception {
        checkIndex(index);
        return elements[index];
    }

    private void checkIndex(int index) throws Exception {
        if (index < 0 || index >= elements.length) {
            throw new Exception("Index is outside the array bounds");
        }
    }

    @Override
    public String toString() {
        StringJoiner values = new StringJoiner(", ", "[", "]");
        for (int i = 0; i < elements.length; i++) {
            values.add(i + "=>\"" + elements[i] + "\"");
        }
        return values.toString();
    }
}
