package service;

import java.util.*;
import model.ReadResp;
import model.StatsResponse;
import model.WriteResp;
import provider.ILevelCache;

public class CacheService<Key, Value> {
    
    private final ILevelCache<Key, Value> multiLevelCache;
    private final List<Double> writeTimes;
    private final List<Double> readTimes;
    private final int lastCount;

    public CacheService(ILevelCache<Key, Value> multiLevelCache, int lastCount) {
        this.multiLevelCache = multiLevelCache;
        this.writeTimes = new ArrayList<>();
        this.readTimes = new ArrayList<>();
        this.lastCount = lastCount;
    }

    public WriteResp set(Key key, Value value) {
        WriteResp writeResp = this.multiLevelCache.set(key, value);
        addTimes(writeResp.getTimeTaken(), writeTimes);
        return writeResp;
    }

    public ReadResp<Value> get(Key key) {
        ReadResp<Value> readResp = this.multiLevelCache.get(key);
        addTimes(readResp.getTotalTime(), readTimes);
        return readResp;
    }

    public StatsResponse stats(){
        return new StatsResponse(getAvgReadTime(), getAvgWriteTime(), multiLevelCache.getUsages());
    }

    public Double getAvgReadTime(){
        return getSum(readTimes) / readTimes.size();
    }

    public Double getAvgWriteTime(){
        return getSum(writeTimes) / writeTimes.size();
    }

    private void addTimes(Double time, List<Double> times){
        if(times.size() == lastCount){
            times.remove(0);
        }

        times.add(time);
    }

    public Double getSum(List<Double> times){
        Double sum = 0.0;
        for(Double time : times){
            sum += time;
        }
        return sum;
    }
}