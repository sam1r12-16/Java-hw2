import java.util.Arrays;

public class MyArrayList<T> extends MyList<T> {

    private Object[] data;

    private int size = 0;

    public MyArrayList() {
        data = new Object[10];
    }

    @Override
    public void add(T value) {

        if (size == data.length) {
            data = Arrays.copyOf(data, data.length * 2);
        }

        data[size] = value;

        size++;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T get(int index) {

        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException("Index: " + index + ", size: " + size);

        return (T) data[index];
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public CustomIterator<T> iterator() {
        return new ArrayListIterator();
    }

    private class ArrayListIterator implements CustomIterator<T> {

        private int cursor = 0;

        @Override
        public boolean hasNext() {
            return cursor < size;
        }

        @Override
        @SuppressWarnings("unchecked")
        public T next() {
            return (T) data[cursor++];
        }
    }
}
