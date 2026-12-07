import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDateTime;

public class PersonnelCabineTest {

    @Test
    public void testRole() {
        PersonnelCabine pc = new PersonnelCabine(
                2, "Paul", "Paris", "0600000000",
                101, "06/12/2026", "Steward");

        assertEquals("Personnel cabine", pc.obtenirRole());
    }

    @Test
    public void testAffectationVol() {
        PersonnelCabine pc = new PersonnelCabine(
                2, "Paul", "Paris", "0600000000",
                101, "06/12/2026", "Steward");

        Vol v = new Vol("AF200", "Paris", "Rome",
                LocalDateTime.of(2026, 12, 10, 10, 0),
                LocalDateTime.of(2026, 12, 10, 12, 0));

        pc.affecterVol(v);

        assertEquals(v, pc.obtenirVol());
    }
}