package month2_oop_errors.week6.project.model.fee;

public final class StandardFeePolicy implements FeePolicy {
    @Override
    public String name() {
        return "Tiêu chuẩn";
    }

    @Override
    public int calculateFee(int daysLate) {
        FeePolicy.validateDays(daysLate);
        return Math.multiplyExact(daysLate, 2);
    }
}
