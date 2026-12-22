
public class Medicao {

    private String data;
    private String hora;
    private int sistolica;
    private int diastolica;
    private boolean estresse;

    public Medicao(String data, String hora,
                   int sistolica, int diastolica,
                   boolean estresse) {

        this.data = data;
        this.hora = hora;
        this.sistolica = sistolica;
        this.diastolica = diastolica;
        this.estresse = estresse;
    }

    public String getData() {
        return data;
    }

    public String getHora() {
        return hora;
    }

    public int getSistolica() {
        return sistolica;
    }

    public int getDiastolica() {
        return diastolica;
    }

    public boolean isEstresse() {
        return estresse;
    }
}
