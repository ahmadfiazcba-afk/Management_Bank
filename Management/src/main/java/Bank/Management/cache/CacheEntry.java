package Bank.Management.cache;

public class CacheEntry<T> {

    private T data;
    private long timestamp;

    public CacheEntry(T data) {
        this.data = data;
        this.timestamp = System.currentTimeMillis();
    }

    public T getData() {
        return data;
    }

    public boolean isExpired() {
        long fifteenMinutes =  15 * 60 * 1000;
        return System.currentTimeMillis() - timestamp > fifteenMinutes;
    }
}