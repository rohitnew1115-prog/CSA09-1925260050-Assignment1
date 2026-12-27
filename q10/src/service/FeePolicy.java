package service;

import java.math.BigDecimal;
import model.Appointment;

public interface FeePolicy {
    BigDecimal calculate(Appointment appointment, boolean eligible);
}
