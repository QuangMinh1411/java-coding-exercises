package month2_oop_errors.week6.project.model.fee;

public final class ChildrenFeePolicy implements FeePolicy {
    @Override
    public String name() {
        return "Trẻ em";
    }

    @Override
    public int calculateFee(int daysLate) {
        FeePolicy.validateDays(daysLate);
        return 0;
    }
}
