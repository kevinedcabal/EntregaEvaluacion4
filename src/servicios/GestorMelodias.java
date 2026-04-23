package servicios;


import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import modelos.*;

public class GestorMelodias {
    private NodoMelodia cabezaMelodia; 
    private static final String[] COLUMNAS = {"Nombre de Melodía", "Estado"};

    public void registrarNuevaMelodia(Melodia m) {
        NodoMelodia nuevo = new NodoMelodia(m);
        if (cabezaMelodia == null) {
            cabezaMelodia = nuevo;
        } else {
            NodoMelodia actual = cabezaMelodia;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevo);
        }
    }
    public Melodia buscarMelodia(String nombre) {
        NodoMelodia actual = cabezaMelodia;
        while (actual != null) {
            if (actual.getMelodia().getNombreMelodia().equalsIgnoreCase(nombre)) {
                return actual.getMelodia();
            }
            actual = actual.getSiguiente();
        }
        return null;
    }


    public void  mostrarEnTabla(JTable tbl) {
        int cantidad = contarNodos();
        String[][] datos = new String[cantidad][COLUMNAS.length];

        NodoMelodia actual = cabezaMelodia;
        int fila = 0;
        
        while (actual != null) {
            Melodia m = actual.getMelodia();
            

            datos[fila][0] = m.getNombreMelodia();
            datos[fila][1] = m.getEstado().toString(); 
            
            actual = actual.getSiguiente(); 
            fila++;
        }

        DefaultTableModel dtm = new DefaultTableModel(datos, COLUMNAS);
        tbl.setModel(dtm);
    }

   
    private int contarNodos() {
        int contador = 0;
        NodoMelodia temporal = cabezaMelodia;
        while (temporal != null) {
            contador++;
            temporal = temporal.getSiguiente();
        }
        return contador;
    }

    public NodoMelodia getCabezaMelodia() { return cabezaMelodia; }
}