package model;

public class AppointmentPatient extends Patient {
    public AppointmentPatient(String id, int age) { super(id, age); }
    public AppointmentPatient(String id) { this(id, 18); }
}
