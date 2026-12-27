import java.nio.file.*;
import java.math.*;
import java.time.*;
import model.*;
import service.*;

public class Q06 {
    public static void main(String[] args) throws Exception {
        String[] a = Files.readString(Path.of(args[0])).trim().split("\\s+");
        Patient[] patients = {new WalkInPatient(a[0],Integer.parseInt(a[1])),new AppointmentPatient(a[2],Integer.parseInt(a[3])),new EmergencyPatient(a[4],Integer.parseInt(a[5]))}; for (Patient p:patients) System.out.println(p.category()+" priority="+p.priority());
    }
}
