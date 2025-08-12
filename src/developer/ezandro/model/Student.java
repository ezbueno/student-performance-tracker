package developer.ezandro.model;

import java.util.concurrent.atomic.AtomicInteger;

public record Student(Integer id, String name, String email) {
    private static final AtomicInteger count = new AtomicInteger(0);

    public Student(String name, String email) {
        this(count.incrementAndGet(), name, email);
    }

    @Override
    public String toString() {
        return "[ID: " + this.id + " - Name: " + this.name + " - Email: " + this.email + "]";
    }
}