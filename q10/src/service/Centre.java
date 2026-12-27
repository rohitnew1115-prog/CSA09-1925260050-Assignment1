package service;

import java.time.LocalDateTime;
import java.util.*;
import model.*;

public final class Centre {
    private final Map<String, Patient> patients = new LinkedHashMap<>();
    private final Map<String, Doctor> doctors = new LinkedHashMap<>();
    private final Map<String, List<LocalDateTime>> slots = new HashMap<>();
    private final List<Appointment> bookings = new ArrayList<>();
    private final List<Patient> waiting = new ArrayList<>();

    public void register(Patient patient) {
        Objects.requireNonNull(patient);
        if (patients.putIfAbsent(patient.id(), patient) != null)
            throw new IllegalArgumentException("Duplicate patient");
    }
    public void addDoctor(Doctor doctor, List<LocalDateTime> times) {
        Objects.requireNonNull(doctor);
        if (doctors.containsKey(doctor.id())) throw new IllegalArgumentException("Duplicate doctor");
        TreeSet<LocalDateTime> ordered = new TreeSet<>(times);
        doctors.put(doctor.id(), doctor);
        slots.put(doctor.id(), new ArrayList<>(ordered));
    }
    public Optional<Appointment> book(String patientId, String doctorId,
                                       Appointment.Mode mode) {
        Patient patient = patients.get(patientId);
        Doctor doctor = doctors.get(doctorId);
        if (patient == null || doctor == null) throw new IllegalArgumentException("Unknown ID");
        Objects.requireNonNull(mode);
        for (LocalDateTime time : slots.get(doctorId)) {
            boolean conflict = bookings.stream().anyMatch(a -> a.time().equals(time)
                && (a.doctor().id().equals(doctorId) || a.patient().id().equals(patientId)));
            if (conflict) continue;
            Appointment booking = new Appointment(patient, doctor, time, mode);
            bookings.add(booking);
            waiting.remove(patient);
            return Optional.of(booking);
        }
        return Optional.empty();
    }
    public void enqueue(String id) {
        Patient p = patients.get(id);
        if (p == null) throw new IllegalArgumentException("Unknown patient");
        if (!waiting.contains(p)) waiting.add(p);
    }
    public Optional<Patient> next() {
        int best = -1;
        for (int i = 0; i < waiting.size(); i++)
            if (best < 0 || waiting.get(i).priority() < waiting.get(best).priority()) best = i;
        return best < 0 ? Optional.empty() : Optional.of(waiting.remove(best));
    }
    public Bill bill(Appointment booking, FeePolicy policy, boolean eligible) {
        if (!bookings.contains(booking)) throw new IllegalArgumentException("Unknown booking");
        return new Bill(booking, policy.calculate(booking, eligible));
    }
    public String summary() {
        return "Patients=" + patients.size() + " bookings=" + bookings.size() + " waiting=" + waiting.size();
    }
}
