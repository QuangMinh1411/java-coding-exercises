package month2_oop_errors.week6.project.model;

final class Text {
    private Text() {
    }

    static String required(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " không được để trống.");
        }
        return value.strip();
    }
}
