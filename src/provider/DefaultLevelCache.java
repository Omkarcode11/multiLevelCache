package provider;

import java.util.Collections;
import java.util.List;
import model.LevelCacheData;
import model.ReadResp;
import model.WriteResp;

public class DefaultLevelCache<Key, Value> implements ILevelCache<Key, Value> {

    private final LevelCacheData levelCacheData;
    private final CacheProvider<Key, Value> cacheProvider;

    private final ILevelCache<Key, Value> next;

    public DefaultLevelCache(LevelCacheData levelCacheData, CacheProvider<Key, Value> cacheProvider, ILevelCache<Key, Value> next) {
        this.levelCacheData = levelCacheData;
        this.cacheProvider = cacheProvider;
        this.next = next;
    }

    @Override
    public WriteResp set(Key key, Value value) {
        // Implementation for setting a key-value pair in the cache
        Double currTime = 0.0;
        Value currLevelValue = this.cacheProvider.get(key);
        currTime += this.levelCacheData.getReadTime();

        if (!value.equals(currLevelValue)) {
            this.cacheProvider.set(key, value);
            currTime += this.levelCacheData.getWriteTime();
        }

        currTime += next.set(key, value).getTimeTaken();

        return new WriteResp(currTime);
    }

    @Override
    public ReadResp<Value> get(Key key) {
        // Implementation for getting a value by key from the cache
        Double currTime = 0.0;
        Value currLevelValue = this.cacheProvider.get(key);
        currTime += this.levelCacheData.getReadTime();

        if(currLevelValue == null) {
            ReadResp<Value> nextLevelResp = next.get(key);
            currTime += nextLevelResp.getTotalTime();
            currLevelValue = nextLevelResp.getValue();

            if(currLevelValue != null) {
                this.cacheProvider.set(key, currLevelValue);
                currTime += this.levelCacheData.getWriteTime();
            }
        }
        return new ReadResp<>(currLevelValue, currTime);
    }

    public List<Double> getUsages(){
        final List<Double> usages;
        if(next == null){
            usages = Collections.emptyList();
        }else {
            usages = next.getUsages();
        }

        usages.add(0, this.cacheProvider.getCurrentUsage());
        return usages;
    }

}
