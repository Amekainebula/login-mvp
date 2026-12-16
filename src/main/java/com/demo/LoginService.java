package com.demo;
import java.util.*;
import java.util.function.LongSupplier;

public class LoginService {
    private static final Map<String,Integer> failures = new HashMap<>();
    private static final Map<String,Long> deadlines = new HashMap<>();
    private final LongSupplier clock;
    public LoginService() { this(System::currentTimeMillis); }
    LoginService(LongSupplier clock) { this.clock = clock; }
    static void reset() { failures.clear(); deadlines.clear(); }
    public String login(String user, String pass) {
        if (!"admin".equals(user) || pass == null || pass.isEmpty()) return null;
        synchronized (failures) {
            long now = clock.getAsLong();
            if (now < deadlines.getOrDefault(user, 0L)) return null;
            deadlines.remove(user);
            if ("password123".equals(pass)) {
                failures.remove(user);
                return "TOKEN-" + now;
            }
            if (failures.merge(user, 1, Integer::sum) == 5) {
                deadlines.put(user, now + 900_000L);
                failures.remove(user);
            }
            return null;
        }
    }
}
