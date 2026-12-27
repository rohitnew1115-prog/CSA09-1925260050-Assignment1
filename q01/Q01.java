import java.nio.file.*;
import java.math.*;
import java.time.*;
import model.*;
import service.*;

public class Q01 {
    public static void main(String[] args) throws Exception {
        String[] a = Files.readString(Path.of(args[0])).trim().split("\\s+");
        var p = new WalkInPatient(a[0], Integer.parseInt(a[1])); var d = new Doctor(a[2], "General", new BigDecimal("200")); System.out.println("Patient " + p.id() + " -> token " + p.token()); System.out.println("Doctor " + d.id() + " -> " + d.speciality());
    }
}
