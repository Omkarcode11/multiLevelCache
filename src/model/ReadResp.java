package model;

public class ReadResp<Value> {
    Value value;
    Double totalTime;

    public ReadResp(Value value, Double totalTime) {
        this.value = value;
        this.totalTime = totalTime;
    }

    public Value getValue() {
        return value;
    }   
    public Double getTotalTime() {
        return totalTime;
    }

}
