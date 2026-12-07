import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class AvionTest {

    // 1
    @Test
    void affecterVol_echoue_quandChevauchement() {
        Avion a = new Avion("F-AV02", "A320", 180);
        Vol v1 = new Vol("TST-AV2a", "Paris", "Montreal",
                LocalDateTime.of(2026, 12, 10, 8, 0),
                LocalDateTime.of(2026, 12, 10, 12, 0));
        Vol v2 = new Vol("TST-AV2b", "Paris", "Montreal",
                LocalDateTime.of(2026, 12, 10, 11, 0),
                LocalDateTime.of(2026, 12, 10, 14, 0));

        assertTrue(a.affecterVol(v1));
        assertFalse(a.affecterVol(v2)); // créneau chevauchant → refusé
    }
}