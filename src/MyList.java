public abstract class MyList<T> {

    public abstract void add(T value);

    public abstract T get(int index);

    public abstract int size();

    public abstract CustomIterator<T> iterator();
}
