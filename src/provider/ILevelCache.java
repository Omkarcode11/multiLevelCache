package provider;

import java.util.List;
import model.ReadResp;
import model.WriteResp;

public interface ILevelCache<Key, Value> {
    
    WriteResp set(Key key, Value value);
    ReadResp get(Key key);
    List<Double> getUsages();
}
