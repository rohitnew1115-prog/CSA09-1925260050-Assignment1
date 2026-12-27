package app;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import model.*;
import service.*;

public final class Checks {
    private static int count;
    private static void check(boolean ok, String name) {
        if (!ok) throw new AssertionError(name);
        count++;
        System.out.println("PASS " + name);
    }
    private static void rejects(Runnable action, String name) {
        try { action.run(); } catch (IllegalArgumentException ex) {
            check(true, name); return;
        }
        throw new AssertionError(name);
    }
    public static void main(String[] args) {
        rejects(() -> new WalkInPatient(" ", 20), "blank ID rejected");
        rejects(() -> new WalkInPatient("X", -1), "negative age rejected");
        rejects(() -> new WalkInPatient("X", 121), "excessive age rejected");
        rejects(() -> new Doctor("D", "General", new BigDecimal("-1")), "negative fee rejected");
        Centre c = new Centre();
        var a = new WalkInPatient("A", 59);
        var b = new AppointmentPatient("B", 60);
        var e = new EmergencyPatient("E", 1);
        for (Patient p : new Patient[]{a, b, e}) { c.register(p); c.enqueue(p.id()); }
        rejects(() -> c.register(a), "duplicate ID rejected");
        check(c.next().orElseThrow().equals(e), "emergency first");
        check(c.next().orElseThrow().equals(b), "senior second");
        check(c.next().orElseThrow().equals(a), "regular last");
        check(c.next().isEmpty(), "empty queue");
        var time = LocalDateTime.parse("2026-12-28T09:00");
        c.addDoctor(new Doctor("D", "General", new BigDecimal("235.50")), List.of(time));
        var booking = c.book("A", "D", Appointment.Mode.TELE).orElseThrow();
        check(booking.mode() == Appointment.Mode.TELE, "tele booking");
        check(c.book("B", "D", Appointment.Mode.IN_PERSON).isEmpty(), "occupied slot refused");
        check(c.bill(booking, new StandardFee(), true).amount().toString().equals("235.50"), "standard fee");
        check(c.bill(booking, new SubsidisedFee(), true).amount().toString().equals("117.75"), "subsidy fee");
        check(c.bill(booking, new SubsidisedFee(), false).amount().toString().equals("235.50"), "ineligible fee");
        check(a.equals(new WalkInPatient("A", 22)) && a.hashCode() == new WalkInPatient("A", 30).hashCode(), "ID equality");
        System.out.println("Passed " + count + " checks");
    }
}
