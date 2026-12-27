import java.nio.file.*;
import java.math.*;
import java.time.*;
import model.*;
import service.*;

public class Q04 {
    public static void main(String[] args) throws Exception {
        String[] a = Files.readString(Path.of(args[0])).trim().split("\\s+");
        var p = new AppointmentPatient(a[0],Integer.parseInt(a[1])); var d = new Doctor(a[2],"General",new BigDecimal(a[3])); var b = new Appointment(p,d,LocalDateTime.parse("2026-12-28T10:00")); System.out.println(b.patient().id()+" with "+b.doctor().id());
    }
}
