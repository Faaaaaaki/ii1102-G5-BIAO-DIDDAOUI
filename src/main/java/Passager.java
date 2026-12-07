import java.util.ArrayList;

public class Passager extends Personne {

    private String passeport;
    private ArrayList<Reservation> reservations = new ArrayList<>();

    public Passager(int id, String n, String a, String c, String p) {
        super(id, n, a, c);
        passeport = p;
    }

    public String getPasseport() {
        return passeport;
    }

    public void setPasseport(String p) {
        passeport = p;
    }

    public void reserverVol(int numero, String date, Vol vol) {
        if (vol != null && vol.getEtat() != EtatVol.ANNULE
                && rechercherReservation(numero) == null) {
            Reservation r = new Reservation(numero, date, this, vol);
            reservations.add(r);
            r.confirmerReservation();
            vol.ajouterPassager(this);
        }
    }

    public Reservation rechercherReservation(int numero) {
        for (Reservation r : reservations) {
            if (r.getNumeroReservation() == numero) {
                return r;
            }
        }
        return null;
    }

    public void annulerReservation(int numero) {
        Reservation r = rechercherReservation(numero);

        if (r != null) {
            r.annulerReservation();
            actualiserPassager(r.getVol());
        }
    }

    public void obtenirReservations(int numero) {
        Reservation r = rechercherReservation(numero);

        if (r != null) {
            System.out.println(r.getNumeroReservation());
            System.out.println(r.getDateReservation());
            System.out.println(r.getStatut());
        }
    }

    public void modifierReservation(int numero, String date) {
        Reservation r = rechercherReservation(numero);

        if (r != null) {
            r.modifierReservation(date);
        }
    }

    public void supprimerReservation(int numero) {
        Reservation r = rechercherReservation(numero);

        if (r != null) {
            reservations.remove(r);
            actualiserPassager(r.getVol());
        }
    }

    private void actualiserPassager(Vol vol) {
        for (Reservation r : reservations) {
            if (r.getVol() == vol &&
                    r.getStatut().equals("Confirmee")) {
                return;
            }
        }

        vol.supprimerPassager(this);
    }

    public ArrayList<Reservation> getReservations() {
        return new ArrayList<>(reservations);
    }
}