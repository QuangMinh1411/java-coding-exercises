package month2_oop_errors.week6.project.model;

public record Member(String id, String name) {
    public Member {
        id = Text.required(id, "Mã thành viên");
        name = Text.required(name, "Tên thành viên");
    }
}
