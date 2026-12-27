package model;

import java.util.Objects;

public abstract class Patient implements QueueEligible, Notifiable {
    private final String id;
    private final int age;
    private final int token;
    private static int sequence;

    protected Patient(String id, int age) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Blank patient ID");
        if (age < 0 || age > 120) throw new IllegalArgumentException("Age outside 0-120");
        this.id = id.strip();
        this.age = age;
        this.token = nextToken();
    }
    private static synchronized int nextToken() {
        if (sequence == Integer.MAX_VALUE) throw new IllegalStateException("Token sequence exhausted");
        return ++sequence;
    }
    public static synchronized int issuedCount() { return sequence; }
    public String id() { return id; }
    public int age() { return age; }
    public int token() { return token; }
    public int priority() { return age >= 60 ? 1 : 2; }
    public String category() { return getClass().getSimpleName(); }
    @Override public String notice() { return "Token " + token + ": " + category(); }
    @Override public final boolean equals(Object other) {
        return other instanceof Patient p && id.equals(p.id);
    }
    @Override public final int hashCode() { return Objects.hash(id); }
}
