public class MyLinkedList<T> extends MyList<T> {

    private static class Node<T> {

        T value;

        Node<T> next;

        Node(T value) {
            this.value = value;
        }
    }

    private Node<T> head;

    private int size = 0;

    @Override
    public void add(T value) {

        Node<T> newNode = new Node<>(value);

        size++;

        if (head == null) {
            head = newNode;
            return;
        }

        Node<T> current = head;

        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
    }

    @Override
    public T get(int index) {

        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException("Index: " + index + ", size: " + size);

        Node<T> current = head;

        int counter = 0;

        while (counter < index) {
            current = current.next;
            counter++;
        }

        return current.value;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public CustomIterator<T> iterator() {
        return new LinkedListIterator();
    }

    private class LinkedListIterator implements CustomIterator<T> {

        private Node<T> current = head;
        @Override
        public boolean hasNext() {
            return current != null;
        }

        @Override
        public T next() {
            T value = current.value;  // сохраняем значение
            current = current.next;   // переход к следующему узлу
            return value;             // возвращаем сохранённое значение
        }
    }
}