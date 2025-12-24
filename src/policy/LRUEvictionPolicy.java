package policy;

public class LRUEvictionPolicy<Key> implements EvictionPolicy<Key> {
    
    @Override
    public void keyAccessed(Key key) {
        // Implementation for LRU eviction policy
    }

    @Override
    public Key evictKey() {
        // Implementation for LRU eviction policy
        return null;
    }
}