package service;

import java.math.BigDecimal;
import model.Appointment;

public final class SubsidisedFee implements FeePolicy {
    @Override public BigDecimal calculate(Appointment appointment, boolean eligible) {
        BigDecimal base = appointment.doctor().fee();
        return eligible ? base.multiply(new BigDecimal("0.50")) : base;
    }
}
