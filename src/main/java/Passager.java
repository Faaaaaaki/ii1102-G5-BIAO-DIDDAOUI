public class Passager extends Personne {

    private String passeport;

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
}