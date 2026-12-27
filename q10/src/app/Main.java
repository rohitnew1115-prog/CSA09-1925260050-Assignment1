package app;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import model.*;
import service.*;

public final class Main {
    public static void main(String[] args) {
        Centre centre = new Centre();
        LocalDateTime start = LocalDateTime.parse("2026-12-28T09:00");
        centre.addDoctor(new Doctor("D1", "General", new BigDecimal("240.00")),
            List.of(start, start.plusMinutes(20)));
        Patient regular = new WalkInPatient("P101", 28);
        Patient senior = new AppointmentPatient("P102", 68);
        Patient urgent = new EmergencyPatient("P103", 35);
        for (Patient p : new Patient[]{regular, senior, urgent}) {
            centre.register(p);
            centre.enqueue(p.id());
        }
        System.out.println("Queue order:");
        while (true) {
            var next = centre.next();
            if (next.isEmpty()) break;
            Patient p = next.get();
            System.out.println(p.id() + " token=" + p.token() + " priority=" + p.priority());
        }
        var booking = centre.book("P102", "D1", Appointment.Mode.TELE).orElseThrow();
        System.out.println("Booking " + booking.time() + " " + booking.mode());
        System.out.println("Standard: " + centre.bill(booking, new StandardFee(), true).amount());
        System.out.println("Subsidised: " + centre.bill(booking, new SubsidisedFee(), true).amount());
        System.out.println(centre.summary());
    }
}
