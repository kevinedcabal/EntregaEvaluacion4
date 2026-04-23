package modelos;

public class NotaMusical extends Melodia {
    private Nota nota;
    private Figura figura;
    private int octava;

public NotaMusical(String nombreMelodia, EstadoMelodia estado, Nota nota, Figura figura, int octava) {
        super(nombreMelodia, estado); 
        this.nota = nota;
        this.figura = figura;
        this.octava = octava;
    }


    public Nota getNota() { return nota; }
    public Figura getFigura() { return figura; }
    public int getOctava() { return octava; }

    public void setNota(Nota nota) {
        this.nota = nota;
    }

    public void setFigura(Figura figura) {
        this.figura = figura;
    }

    public void setOctava(int octava) {
        this.octava = octava;
    }

    @Override
    public String toString() {
        return "[" + nombreMelodia + "] Nota: " + nota + " (" + figura + ") Octava: " + octava;
    }
}