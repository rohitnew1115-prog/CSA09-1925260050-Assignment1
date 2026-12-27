import java.nio.file.*;
import java.math.*;
import java.time.*;
import model.*;
import service.*;

public class Q08 {
    public static void main(String[] args) throws Exception {
        String[] a = Files.readString(Path.of(args[0])).trim().split("\\s+");
        Patient p = new EmergencyPatient(a[0],Integer.parseInt(a[1])); QueueEligible q=p; Notifiable n=p; System.out.println(n.notice()+" urgent="+q.urgent()); System.out.println(Notifiable.deskMessage(p.token()));
    }
}
