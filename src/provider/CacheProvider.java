package provider;

import exception.StorageFullException;
import policy.EvictionPolicy;
import storage.Storage;

public class CacheProvider<Key, Value> {

    private final EvictionPolicy<Key> evictionPolicy;
    private final Storage<Key, Value> store;

    public CacheProvider(EvictionPolicy<Key> evictionPolicy, Storage<Key, Value> store) {
        this.evictionPolicy = evictionPolicy;
        this.store = store;
    }

    public void set(Key key, Value value) {
        try {
            this.store.add(key, value);
            this.evictionPolicy.keyAccessed(key);
        } catch (StorageFullException e) {
            final Key keyToRemove = evictionPolicy.evictKey();
            if (keyToRemove == null) {
                throw new RuntimeException("Eviction policy returned null key");
            }

            this.store.remove(keyToRemove);
            set(key, value);
        }
    }

    public Value get(Key key) {
        final Value value = this.store.get(key);
        if (value != null) {
            this.evictionPolicy.keyAccessed(key);
        }
        return value;
    }

    public double getCurrentUsage() {
        return this.store.getCurrentUsage();
    }
}
