public class Reservation {

    private int numeroReservation;
    private String dateReservation;
    private String statut;
    private Passager passager;
    private Vol vol;

    public Reservation(int numero, String date, Passager p, Vol v) {
        numeroReservation = numero;
        dateReservation = date;
        passager = p;
        vol = v;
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

    public Passager getPassager() {
        return passager;
    }

    public Vol getVol() {
        return vol;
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