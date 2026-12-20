package month2_oop_errors.week6.wednesday;

import month2_oop_errors.week6.tuesday.FeePolicy;

import java.util.Objects;

public class LibraryFeeService {
    private final FeePolicy feePolicy;

    public LibraryFeeService(FeePolicy feePolicy) {
        this.feePolicy = Objects.requireNonNull(feePolicy, "feePolicy không được null");
    }

    public int calculateLateFee(int daysLate) {
        return feePolicy.calculateFee(daysLate);
    }
}
