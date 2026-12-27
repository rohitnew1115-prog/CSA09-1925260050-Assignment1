import java.nio.file.*;
import java.math.*;
import java.time.*;
import model.*;
import service.*;

public class Q09 {
    public static void main(String[] args) throws Exception {
        String[] a = Files.readString(Path.of(args[0])).trim().split("\\s+");
        try { new WalkInPatient(a[0],Integer.parseInt(a[1])); throw new AssertionError(); } catch (IllegalArgumentException ex) { System.out.println("Rejected: "+ex.getMessage()); }
    }
}
