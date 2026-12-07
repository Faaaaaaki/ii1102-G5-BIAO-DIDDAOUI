import java.util.ArrayList;

public class GestionReservations {

    private ArrayList<Reservation> reservations = new ArrayList<>();

    public void ajouter(Reservation r) {
        reservations.add(r);
    }

    public Reservation rechercher(int numero) {
        for (Reservation r : reservations) {
            if (r.getNumeroReservation() == numero) {
                return r;
            }
        }
        return null;
    }

    public void modifier(int numero, String date) {
        Reservation r = rechercher(numero);

        if (r != null) {
            r.modifierReservation(date);
        }
    }

    public void supprimer(int numero) {
        Reservation r = rechercher(numero);

        if (r != null) {
            reservations.remove(r);
        }
    }

    public void afficher() {
        for (Reservation r : reservations) {
            System.out.println(r.getNumeroReservation());
            System.out.println(r.getDateReservation());
            System.out.println(r.getStatut());
        }
    }
}