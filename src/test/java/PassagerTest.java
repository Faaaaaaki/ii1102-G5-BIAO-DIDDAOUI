import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDateTime;

public class PassagerTest {

    @Test
    public void testConstructeur() {
        Passager p = new Passager(1, "Samy", "Paris",
                "0600000000", "AB123456");

        assertEquals("Samy", p.getNom());
        assertEquals("AB123456", p.getPasseport());
    }

    @Test
    public void testReservation() {
        Passager p = new Passager(1, "Samy", "Paris",
                "0600000000", "AB123456");

        Vol v = new Vol("AF100", "Paris", "Rome",
                LocalDateTime.of(2026, 12, 10, 10, 0),
                LocalDateTime.of(2026, 12, 10, 12, 0));

        assertDoesNotThrow(() ->
                p.reserverVol(1, "06/12/2026", v));

        assertDoesNotThrow(() ->
                p.obtenirReservations(1));
    }
}