public class PersonnelCabine extends Employe {

    private String qualification;
    private Vol vol;

    public PersonnelCabine(int id, String n, String a, String c,
                           int numero, String date, String q) {

        super(id, n, a, c, numero, date);
        qualification = q;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String q) {
        qualification = q;
    }

    public String obtenirRole() {
        return "Personnel cabine";
    }

    public void affecterVol(Vol v) {
        vol = v;
    }

    public Vol obtenirVol() {
        return vol;
    }
}