package model;

import java.time.LocalDateTime;
import java.util.Objects;

public final class Appointment {
    public enum Mode { IN_PERSON, TELE }
    private final Patient patient;
    private final Doctor doctor;
    private final LocalDateTime time;
    private final Mode mode;
    public Appointment(Patient patient, Doctor doctor, LocalDateTime time) {
        this(patient, doctor, time, Mode.IN_PERSON);
    }
    public Appointment(Patient patient, Doctor doctor, LocalDateTime time, Mode mode) {
        this.patient = Objects.requireNonNull(patient);
        this.doctor = Objects.requireNonNull(doctor);
        this.time = Objects.requireNonNull(time);
        this.mode = Objects.requireNonNull(mode);
    }
    public Patient patient() { return patient; }
    public Doctor doctor() { return doctor; }
    public LocalDateTime time() { return time; }
    public Mode mode() { return mode; }
}
