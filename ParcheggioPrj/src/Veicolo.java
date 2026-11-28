import java.time.LocalDateTime;

public class Veicolo {
    private String targa;
    private String proprietario;
    private LocalDateTime dataOraIngresso;
    private LocalDateTime dataOraUscita;

    /**
     * Costruttore
     * @param targa
     * @param proprietario
     */
    public Veicolo(String targa, String proprietario, LocalDateTime dataOraIngresso) {
        this.targa = targa;
        this.proprietario = proprietario;
        this.dataOraIngresso = dataOraIngresso;
        this.dataOraUscita = null;
    }


    // Da completare con il getter di dataOraIngresso.
    
    @Override
    public String toString() {
        return "Veicolo [targa=" + targa + ", proprietario=" + proprietario + "]";
    }
    public String getTarga() {
        return targa;
    }
    public String getProprietario() {
        return proprietario;
    }
    public void setTarga(String targa) {
        this.targa = targa;
    }
    public void setProprietario(String proprietario) {
        this.proprietario = proprietario;
    }

    
}
