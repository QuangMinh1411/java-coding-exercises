package month2_oop_errors.week1.wednesday;

public class Member {
    private final String id;
    private final String name;

    public Member(String id, String name) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id không được để trống.");
        }
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
