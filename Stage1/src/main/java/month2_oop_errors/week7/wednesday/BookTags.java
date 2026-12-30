package month2_oop_errors.week7.wednesday;

import java.util.ArrayList;
import java.util.List;

/** Thẻ sách bất biến; không chấp nhận list null hoặc phần tử null. */
public final class BookTags {
    private final String id;
    private final List<String> tag;

    public BookTags(String id, List<String> tag) {
        this.id = id;
        this.tag = List.copyOf(tag);
    }

    public String getId() {
        return id;
    }

    /** Trả về bản sao có thể sửa mà không ảnh hưởng đến trạng thái object. */
    public List<String> getTag() {
        return new ArrayList<>(tag);
    }
}
