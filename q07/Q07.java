import java.nio.file.*;
import java.math.*;
import java.time.*;
import model.*;
import service.*;

public class Q07 {
    public static void main(String[] args) throws Exception {
        String[] a = Files.readString(Path.of(args[0])).trim().split("\\s+");
        Patient[] ps = {new AppointmentPatient(a[0],Integer.parseInt(a[1])),new EmergencyPatient(a[2],Integer.parseInt(a[3]))}; for (Patient p:ps) System.out.println(p.id()+" "+p.priority()); System.out.println(label(ps[0])); System.out.println(label(ps[0].priority()));
    }
    static String label(Patient p) { return "Patient "+p.id(); }
    static String label(int priority) { return "Priority "+priority; }
}
