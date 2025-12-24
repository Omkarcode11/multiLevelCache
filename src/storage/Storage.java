package storage;

import exception.StorageFullException;

public interface Storage<Key, Value> {

    void add(Key key, Value value) throws StorageFullException;

    Value get(Key key);

    void remove(Key key);

    double getCurrentUsage();
}
