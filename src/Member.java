import java.util.UUID;

public class Member {
    private UUID id;
    private String fullName;
    private int age;
    private boolean active;

    public Member(String fullName, int age, boolean active) {
        if (fullName == null || fullName.isEmpty() || age <= 0)
            throw new IllegalArgumentException();

        this.id = UUID.randomUUID();
        this.fullName = fullName;
        this.age = age;
        this.active = active;
    }

    public String getFullName() {
        return fullName;
    }

    public boolean isActive() {
        return active;
    }

    @Override
    public String toString() {
        return fullName + " (" + age + ")";
    }
}