package model;

public class LevelCacheData {

    int readTime;
    int writeTime;

    public LevelCacheData(int readTime, int writeTime) {
        this.readTime = readTime;
        this.writeTime = writeTime;
    }

    public int getReadTime() {
        return readTime;
    }

    public int getWriteTime() {
        return writeTime;
    }

    public void setWriteTime(int writeTime) {
        this.writeTime = writeTime;
    }

    public void setReadTime(int readTime) {
        this.readTime = readTime;
    }

}
