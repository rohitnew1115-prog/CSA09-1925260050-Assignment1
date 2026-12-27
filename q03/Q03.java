import java.nio.file.*;
import java.math.*;
import java.time.*;
import model.*;
import service.*;

public class Q03 {
    public static void main(String[] args) throws Exception {
        String[] a = Files.readString(Path.of(args[0])).trim().split("\\s+");
        Centre c = new Centre(); for (int i=0;i<3;i++) { Patient p = i==2 ? new EmergencyPatient(a[i*2],Integer.parseInt(a[i*2+1])) : new WalkInPatient(a[i*2],Integer.parseInt(a[i*2+1])); c.register(p); c.enqueue(p.id()); } while (c.next().map(p -> { System.out.println(p.id()); return true; }).orElse(false)) {}
    }
}
