import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
public class App {
    public static void main(String[] args) throws Exception {
        LocalDateTime do1 = LocalDateTime.of(2026, 01, 01, 10, 20);
        LocalDateTime do2 = LocalDateTime.of(2026, 01, 01, 10, 24);

        // Usa l'enumerativo ChronoUnit.MINUTES per calcolare la durata in minuti tra una data e un'altra
        long cu = ChronoUnit.MINUTES.between(do1, do2);       
        System.out.println("Minuti "+ cu);
    }
}
