import java.nio.file.*;
import java.math.*;
import java.time.*;
import model.*;
import service.*;

public class Q02 {
    public static void main(String[] args) throws Exception {
        String[] a = Files.readString(Path.of(args[0])).trim().split("\\s+");
        String[] doctors = {a[0]}; LocalTime[][] slots = {{LocalTime.parse(a[1]), LocalTime.parse(a[2])}}; BigDecimal fee = new BigDecimal(a[3]); System.out.println(doctors[0] + " " + slots[0][1] + " fee=" + fee);
    }
}
