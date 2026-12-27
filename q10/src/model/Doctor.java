package model;

import java.math.BigDecimal;

public final class Doctor {
    private final String id;
    private final String speciality;
    private final BigDecimal fee;
    public Doctor(String id, String speciality, BigDecimal fee) {
        if (id == null || id.isBlank() || speciality == null || speciality.isBlank())
            throw new IllegalArgumentException("Doctor ID and speciality required");
        if (fee == null || fee.signum() < 0) throw new IllegalArgumentException("Invalid fee");
        this.id = id.strip();
        this.speciality = speciality.strip();
        this.fee = fee;
    }
    public String id() { return id; }
    public String speciality() { return speciality; }
    public BigDecimal fee() { return fee; }
}
