package model;

public final class EmergencyPatient extends Patient {
    public EmergencyPatient(String id, int age) { super(id, age); }
    @Override public int priority() { return 0; }
}
