package servicios;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import modelos.*;
public class GestorNota {

    public void cargarNotaEnMelodia(Melodia melodia, NotaMusical notaMusical) {

        NodoNota nuevoNodo = new NodoNota(notaMusical);

        if (melodia.getCabezaNota() == null) {
            melodia.setCabezaNota(nuevoNodo);
        } else {
            NodoNota actual = melodia.getCabezaNota();
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevoNodo);
        }
    }

    public void mostrarNotasEnTabla(Melodia melodia, JTable tbl) {
        String[] columnasNotas = {"Nota", "Figura", "Octava"};

        int cantidad = contarNodosNotas(melodia);
        String[][] datos = new String[cantidad][columnasNotas.length];

        NodoNota actual = melodia.getCabezaNota();
        int fila = 0;

        while (actual != null) {
            NotaMusical nota = actual.getNotaMusical();

            datos[fila][0] = nota.getNota().toString();
            datos[fila][1] = nota.getFigura().toString();
            datos[fila][2] = String.valueOf(nota.getOctava());

            actual = actual.getSiguiente(); 
            fila++;
        }

        DefaultTableModel dtm = new DefaultTableModel(datos, columnasNotas);
        tbl.setModel(dtm);
    }

    private int contarNodosNotas(Melodia melodia) {
        int contador = 0;
        NodoNota temporal = melodia.getCabezaNota();
        while (temporal != null) {
            contador++;
            temporal = temporal.getSiguiente();
        }
        return contador;
    }


    public void modificarNotaEnPosicion(Melodia melodia, int indice, Nota n, Figura f, int o) {
       NodoNota actual = melodia.getCabezaNota();
        int contador = 0;

        while (actual != null) {
            if (contador == indice) {
                NotaMusical notaObj = actual.getNotaMusical();
                notaObj.setNota(n);
                notaObj.setFigura(f);
                notaObj.setOctava(o);
                break;
            }
            actual = actual.getSiguiente();
            contador++;
        }
    }


    public void eliminarNotaEnPosicion(Melodia melodia, int indice) {
        if (melodia.getCabezaNota() == null) return;

        if (indice == 0) {
            melodia.setCabezaNota(melodia.getCabezaNota().getSiguiente());
            return;
        }

        NodoNota actual = melodia.getCabezaNota();
        int contador = 0;

        while (actual != null && contador < indice - 1) {
            actual = actual.getSiguiente();
            contador++;
        }
        if (actual != null && actual.getSiguiente() != null) {
            actual.setSiguiente(actual.getSiguiente().getSiguiente());
        }
    }    
}