public class Reservation {

    private int numeroReservation;
    private String dateReservation;
    private String statut;

    public Reservation(int numero, String date) {
        numeroReservation = numero;
        dateReservation = date;
        statut = "En attente";
    }

    public int getNumeroReservation() {
        return numeroReservation;
    }

    public String getDateReservation() {
        return dateReservation;
    }

    public String getStatut() {
        return statut;
    }

    public void confirmerReservation() {
        statut = "Confirmee";
    }

    public void annulerReservation() {
        statut = "Annulee";
    }

    public void modifierReservation(String date) {
        dateReservation = date;
    }
}