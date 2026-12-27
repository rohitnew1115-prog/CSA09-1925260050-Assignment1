package service;

import java.math.BigDecimal;
import model.Appointment;

public final class StandardFee implements FeePolicy {
    @Override public BigDecimal calculate(Appointment appointment, boolean eligible) {
        return appointment.doctor().fee();
    }
}
