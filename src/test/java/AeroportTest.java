import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class AeroportTest {

    // 6
    @Test
    void affecterVol_departEtArrivee() {
        Aeroport cdg = new Aeroport("CDG", "Paris", "Roissy");
        Vol v = new Vol("TST-AP1", "Paris", "Dakar",
                LocalDateTime.of(2026, 12, 13, 8, 0),
                LocalDateTime.of(2026, 12, 13, 14, 0));

        cdg.affecterVol(v, true);
        assertTrue(cdg.getDeparts().contains(v));
        assertFalse(cdg.getArrivees().contains(v));
    }
}