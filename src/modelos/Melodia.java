package modelos;

public class Melodia {
    protected String nombreMelodia;
    protected EstadoMelodia estado;
    private NodoNota cabezaNota; 

    public Melodia(String nombreMelodia, EstadoMelodia estado) {
        this.nombreMelodia = nombreMelodia;
        this.estado = estado;
        this.cabezaNota = null;
    }


    public NodoNota getCabezaNota() {
        return cabezaNota;
    }

    public void setCabezaNota(NodoNota cabezaNota) {
        this.cabezaNota = cabezaNota;
    }
    public String getNombreMelodia() { return nombreMelodia; }
    public EstadoMelodia getEstado() { return estado; }
}