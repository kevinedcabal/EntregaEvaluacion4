package modelos;

public class NodoMelodia {
    private Melodia melodia;
    private NodoMelodia siguiente;

    public NodoMelodia(Melodia melodia) {
        this.melodia = melodia;
        this.siguiente = null;
    }

    public Melodia getMelodia() { return melodia; }
    public NodoMelodia getSiguiente() { return siguiente; }
    public void setSiguiente(NodoMelodia siguiente) { this.siguiente = siguiente; }
}