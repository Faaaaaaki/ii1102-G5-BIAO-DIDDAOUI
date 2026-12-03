public class Pilote extends Employe {

    private String licence;
    private int heuresDeVol;
    private Vol vol;

    public Pilote(int id, String n, String a, String c,
                  int numero, String date, String l, int h) {

        super(id, n, a, c, numero, date);
        licence = l;
        heuresDeVol = h;
    }

    public String getLicence() {
        return licence;
    }

    public int getHeuresDeVol() {
        return heuresDeVol;
    }

    public void setLicence(String l) {
        licence = l;
    }

    public void setHeuresDeVol(int h) {
        heuresDeVol = h;
    }

    public String obtenirRole() {
        return "Pilote";
    }

    public void affecterVol(Vol v) {
        vol = v;
    }

    public Vol obtenirVol() {
        return vol;
    }
}