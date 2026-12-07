import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDateTime;

public class PiloteTest {

    @Test
    public void testRole() {
        Pilote p = new Pilote(1, "Samy", "Paris",
                "0600000000", 100, "06/12/2026",
                "LIC123", 500);

        assertEquals("Pilote", p.obtenirRole());
    }

    @Test
    public void testAffectationVol() {
        Pilote p = new Pilote(1, "Samy", "Paris",
                "0600000000", 100, "06/12/2026",
                "LIC123", 500);

        Vol v = new Vol("AF100", "Paris", "Rome",
                LocalDateTime.of(2026, 12, 10, 10, 0),
                LocalDateTime.of(2026, 12, 10, 12, 0));

        p.affecterVol(v);

        assertEquals(v, p.obtenirVol());
    }
}