package model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public final class Bill {
    private final Appointment appointment;
    private final BigDecimal amount;
    private boolean paid;
    public Bill(Appointment appointment, BigDecimal amount) {
        this.appointment = Objects.requireNonNull(appointment);
        if (amount == null || amount.signum() < 0) throw new IllegalArgumentException("Invalid bill");
        this.amount = amount.setScale(2, RoundingMode.HALF_UP);
    }
    public Appointment appointment() { return appointment; }
    public BigDecimal amount() { return amount; }
    public boolean paid() { return paid; }
    public void markPaid() { paid = true; }
}
