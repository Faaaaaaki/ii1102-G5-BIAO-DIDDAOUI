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

        p.reserverVol(1, "07/12/2026", v);

        assertNotNull(p.rechercherReservation(1));
        assertEquals(1, p.getReservations().size());
        assertEquals("Confirmee",
                p.rechercherReservation(1).getStatut());
    }

    @Test
    public void testAnnulation() {
        Passager p = new Passager(1, "Samy", "Paris",
                "0600000000", "AB123456");

        Vol v = new Vol("AF100", "Paris", "Rome",
                LocalDateTime.of(2026, 12, 10, 10, 0),
                LocalDateTime.of(2026, 12, 10, 12, 0));

        p.reserverVol(1, "07/12/2026", v);
        p.annulerReservation(1);

        assertEquals("Annulee",
                p.rechercherReservation(1).getStatut());
    }

    @Test
    public void testDoublon() {
        Passager p = new Passager(1, "Samy", "Paris",
                "0600000000", "AB123456");

        Vol v = new Vol("AF100", "Paris", "Rome",
                LocalDateTime.of(2026, 12, 10, 10, 0),
                LocalDateTime.of(2026, 12, 10, 12, 0));

        p.reserverVol(1, "07/12/2026", v);
        p.reserverVol(1, "07/12/2026", v);

        assertEquals(1, p.getReservations().size());
    }
}