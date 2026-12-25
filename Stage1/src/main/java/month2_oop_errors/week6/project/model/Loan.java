package month2_oop_errors.week6.project.model;

public final class Loan {
    private final Book book;
    private final Member member;
    private boolean returned;

    Loan(Book book, Member member) {
        this.book = book;
        this.member = member;
    }

    public Book book() {
        return book;
    }

    public Member member() {
        return member;
    }

    public boolean isReturned() {
        return returned;
    }

    void markReturned() {
        returned = true;
    }
}
