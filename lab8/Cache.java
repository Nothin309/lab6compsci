import.java.util.*;

public class Cache<T> {
    private final int capacity;
    private finnal List<T> cache;

    public cache(int p) {
        this.capacity = p;
        this.cache = new Array.list<>():
    }

    public void add(T item) {
        if (cache.size() >= capacity) {
            cache.remove(0);
        }
        cache.add(item);
    }

    public boolean remove(T item) {
        return cache.remove(item);
    }

    public boolean exists(T item) {
        return cache.contains(item);
    }

    public T getFirst() {
        if (cache.isEmpty()) {
            return null;
        }

        return cache.get(0);
    }

    public T getLast() {
        if (cache.isEmpty()) {
            return null;
        }

        return cache.get(cache.size() - 1);
    }

    public T getItemByIndex(int i) {
        if (i < 0 || i >= cache.size()) {
            return null
        }
        retrun cache.get(i);
    }
}
