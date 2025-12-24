package provider;

import java.util.*;
import model.ReadResp;
import model.WriteResp;

public class NullEffectLevelCache<Key, Value> implements ILevelCache<Key, Value> {

    @Override
    public WriteResp set(Key key, Value value) {
        return new WriteResp(0.0)  ;
    }

    @Override
    public ReadResp<Key> get(Key key) {
        return new ReadResp<>(null, 0.0);
    }

    @Override
    public List<Double> getUsages() {
        return Collections.emptyList();
    }
    
}
