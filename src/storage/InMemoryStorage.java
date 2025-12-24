package storage;

import java.util.HashMap;

public class InMemoryStorage<Key, Value> implements Storage<Key, Value> {

    private final HashMap<Key, Value> storage;
    private final int capacity;

    public InMemoryStorage(int capacity) {
        this.storage = new HashMap<Key, Value>();
        this.capacity = capacity;
    }

    public void add(Key key, Value value) {
        if(isStorageFull()) {
            throw new RuntimeException("Storage Full");
        }
        this.storage.put(key, value);
    }

    public Value get(Key key) {
        return this.storage.get(key);
    }

    public void remove(Key key) {
        this.storage.remove(key);
    }

    public double getCurrentUsage() {
        return (double) this.storage.size() / this.capacity;
    }

    private boolean isStorageFull() {
        return this.storage.size() >= capacity;
    }   
    
}
