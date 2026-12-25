package month2_oop_errors.week6.project.model.fee;

public final class GraceFeePolicy implements FeePolicy {
    @Override
    public String name() {
        return "Ân hạn";
    }

    @Override
    public int calculateFee(int daysLate) {
        FeePolicy.validateDays(daysLate);
        return Math.multiplyExact(Math.max(0, daysLate - 3), 2);
    }
}
