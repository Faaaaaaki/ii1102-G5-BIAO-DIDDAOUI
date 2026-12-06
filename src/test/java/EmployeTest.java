import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EmployeTest {

    @Test
    public void testConstructeur() {
        Employe e = new Employe(1, "Samy", "Paris",
                "0600000000", 100, "06/12/2026");

        assertEquals("Samy", e.getNom());
        assertEquals(100, e.getNumeroEmploye());
        assertEquals("06/12/2026", e.getDateEmbauche());
    }

    @Test
    public void testRole() {
        Employe e = new Employe(1, "Samy", "Paris",
                "0600000000", 100, "06/12/2026");

        assertEquals("Employe", e.obtenirRole());
    }
}