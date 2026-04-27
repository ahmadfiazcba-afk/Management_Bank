package Bank.Management.cache;

import java.util.concurrent.ConcurrentHashMap;

public class AccountCache<T> {

    private static ConcurrentHashMap<String, CacheEntry<?>> cache = new ConcurrentHashMap<>();

    public void put(String email, T data) {

        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }

        if (data == null) {
            throw new IllegalArgumentException("Data cannot be null");
        }

        cache.put(email, new CacheEntry<>(data));
    }

    public T get(String email) {

        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }

        CacheEntry<?> entry = cache.get(email);

        if (entry == null) {
            System.out.println("[Cache] Miss: " + email);
            return null;
        }

        if (entry.isExpired()) {
            cache.remove(email);
            System.out.println("[Cache] Expired: " + email);
            return null;
        }

        System.out.println("[Cache] Hit: " + email);
        return (T) entry.getData();
    }

    public void update(String email, T data) {

        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }

        if (data == null) {
            throw new IllegalArgumentException("Data cannot be null");
        }

        cache.put(email, new CacheEntry<>(data));
    }

    public void remove(String email) {

        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }

        cache.remove(email);
    }

    public boolean exists(String email) {

        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }

        CacheEntry<?> entry = cache.get(email);

        if (entry == null) return false;

        if (entry.isExpired()) {
            cache.remove(email);
            return false;
        }

        return true;
    }

    public void printAll() {

        if (cache.isEmpty()) {
            System.out.println("(Cache empty)");
        } else {
            for (CacheEntry<?> entry : cache.values()) {
                if (!entry.isExpired()) {
                    System.out.println(entry.getData());
                }
            }
        }
    }
}