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
        Reservation r = new Reservation(numero, date, this, vol);
        reservations.add(r);
        r.confirmerReservation();
        vol.ajouterPassager(this);
    }

    public void annulerReservation(int numero) {
        for (Reservation r : reservations) {
            if (r.getNumeroReservation() == numero) {
                r.annulerReservation();
            }
        }
    }

    public void obtenirReservations(int numero) {
        for (Reservation r : reservations) {
            if (r.getNumeroReservation() == numero) {
                System.out.println(r.getNumeroReservation());
                System.out.println(r.getDateReservation());
                System.out.println(r.getStatut());
            }
        }
    }
}