import java.nio.file.*;
import java.math.*;
import java.time.*;
import model.*;
import service.*;

public class Q05 {
    public static void main(String[] args) throws Exception {
        String[] a = Files.readString(Path.of(args[0])).trim().split("\\s+");
        new WalkInPatient(a[0],Integer.parseInt(a[1])); new AppointmentPatient(a[2],Integer.parseInt(a[3])); System.out.println("Tokens issued: " + Patient.issuedCount());
    }
}
