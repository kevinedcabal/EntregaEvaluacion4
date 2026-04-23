package modelos;

public class NodoNota {
    private NotaMusical notaMusical;
    private NodoNota siguiente;

    public NodoNota(NotaMusical notaMusical) {
        this.notaMusical = notaMusical;
        this.siguiente = null;
    }

    public NotaMusical getNotaMusical() { return notaMusical; }
    public NodoNota getSiguiente() { return siguiente; }
    public void setSiguiente(NodoNota siguiente) { this.siguiente = siguiente; }
}