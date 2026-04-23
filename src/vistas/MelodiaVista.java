package vistas;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.awt.event.ActionEvent;

import modelos.*;
import servicios.*;

public class MelodiaVista extends JFrame {
    JTabbedPane tp;
    private JPanel pnlAgregar; 
    private JTable tableMelodias;
    private GestorMelodias gestor = new GestorMelodias();  
    private GestorNota ges = new GestorNota();
    private JButton btnEliminarNota;
    private JButton btnModificarNota;
    private JButton btnGuardarNota;
    String nombreMelodiaSeleccionada = "";
    private static final String EXTENSION_JSON = "json";
    private static final String DESCRIPCION_JSON = "Archivos JSON (.json)";


    public MelodiaVista()  {
        setTitle("Editor de Melodías");
        setSize(600, 400);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);



        JPanel pnlPrincipal = new JPanel();
        pnlPrincipal.setLayout(new BoxLayout(pnlPrincipal, BoxLayout.Y_AXIS));
        JPanel pnlSecuendario = new JPanel();
        pnlSecuendario.setLayout(new BoxLayout(pnlSecuendario, BoxLayout.Y_AXIS));
        pnlAgregar = new JPanel();
        pnlAgregar.setPreferredSize(new Dimension(pnlAgregar.getWidth(), 10)); 
        pnlAgregar.setLayout(null);
    







        JButton btnBuscarMelodia= new JButton("Regresar a Melodias");
        btnBuscarMelodia.setBounds(10, 10, 140, 30);
        btnBuscarMelodia.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
               btnBuscarMelodiaClick();
            }
        });
        pnlAgregar.add(btnBuscarMelodia);

        JButton bntModificarMelodia= new JButton("Modificar Melodia");
        bntModificarMelodia.setBounds(10, 40, 140, 30);
        bntModificarMelodia.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                bntModificarMelodiaClick();
            }
        });
        pnlAgregar.add(bntModificarMelodia);


        btnGuardarNota= new JButton("Agregar Nota");
        btnGuardarNota.setBounds(170, 10, 130, 30);
        btnGuardarNota.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                BtnGuardarNotaClick();
            }
        });
        btnGuardarNota.setEnabled(false); 
        pnlAgregar.add(btnGuardarNota);

        btnModificarNota= new JButton("Modificar Nota");
        btnModificarNota.setBounds(170, 40, 130, 30);
        btnModificarNota.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                BtnModificarNotaClick();
            }
        });
        btnModificarNota.setEnabled(false); 
        pnlAgregar.add(btnModificarNota);
        
        btnEliminarNota = new JButton("Eliminar Nota");
        btnEliminarNota.setBounds(170, 70, 130, 30);
        btnEliminarNota.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                BtnEliminarNotaClick();
            }
        });
        btnEliminarNota.setEnabled(false); 
        pnlAgregar.add(btnEliminarNota);

        JButton btnSubirMelodia= new JButton("Subir Melodia");
        btnSubirMelodia.setBounds(305, 10, 110, 90);
        btnSubirMelodia.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                btnSubirMelodiaClick();
            }
        });
        pnlAgregar.add(btnSubirMelodia);

        JButton btnReproducirMelodia= new JButton("Reproducir Melodia");
        btnReproducirMelodia.setBounds(415, 10, 150, 90);
        btnReproducirMelodia.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                btnReproducirMelodiaClick();
            
            }
        });
        pnlAgregar.add(btnReproducirMelodia);




        tableMelodias = new JTable();
        JScrollPane spListaEnvios = new JScrollPane(tableMelodias);
        spListaEnvios.setBounds(10, 110, 555, 180);
        gestor.mostrarEnTabla(tableMelodias);
        pnlAgregar.add(spListaEnvios);



        
        pnlPrincipal.add(pnlAgregar);

        JScrollPane spPrincipal = new JScrollPane(pnlPrincipal);
        spPrincipal.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        JScrollPane spSegundario = new JScrollPane(pnlSecuendario);
        spSegundario.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        tp = new JTabbedPane();

        tp.addTab("Creador",spPrincipal);

        add(tp, BorderLayout.CENTER);



    }

     private void bntModificarMelodiaClick() {
        if (tableMelodias.getSelectedRow() >= 0) {
            nombreMelodiaSeleccionada = (String) tableMelodias.getValueAt(tableMelodias.getSelectedRow(), 0);
            Melodia melodiaSeleccionada = gestor.buscarMelodia(nombreMelodiaSeleccionada);  
    
            if (melodiaSeleccionada != null) {
                btnGuardarNota.setEnabled(true);
                btnModificarNota.setEnabled(true);
                btnEliminarNota.setEnabled(true);
                ges.mostrarNotasEnTabla(gestor.buscarMelodia(nombreMelodiaSeleccionada), tableMelodias);
                
            } else {
                JOptionPane.showMessageDialog(this, "Error: No se encontró la melodía seleccionada.");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Debe seleccionar una Melodia para modificar.");
        }
    }

    private void btnSubirMelodiaClick() {
        JFileChooser selectorArchivos = new JFileChooser();
        FileNameExtensionFilter filtro = new FileNameExtensionFilter(DESCRIPCION_JSON, EXTENSION_JSON);
        selectorArchivos.setFileFilter(filtro);
        selectorArchivos.setMultiSelectionEnabled(false);
    
        int resultado = selectorArchivos.showOpenDialog(this);
    
        if (resultado == JFileChooser.APPROVE_OPTION) {
            File archivoSeleccionado = selectorArchivos.getSelectedFile();
            
            String nombreExtraido = archivoSeleccionado.getName().replace(".json", "");
        
            if (gestor.buscarMelodia(nombreExtraido) != null) {
                JOptionPane.showMessageDialog(this, 
                    "Error: La melodía '" + nombreExtraido + "' ya fue cargada previamente.", 
                    "Duplicado", JOptionPane.ERROR_MESSAGE);
            } else {
                Melodia nuevaMelodia = new Melodia(nombreExtraido, EstadoMelodia.CARGADA);
                gestor.registrarNuevaMelodia(nuevaMelodia);
                leerNotas(nombreExtraido, archivoSeleccionado, nuevaMelodia);

                gestor.mostrarEnTabla(tableMelodias);

                JOptionPane.showMessageDialog(this, "Melodía '" + nombreExtraido + "' cargada con éxito.");
            }
        }
    }
    private void btnBuscarMelodiaClick() {
            btnGuardarNota.setEnabled(false);
            btnModificarNota.setEnabled(false);
            btnEliminarNota.setEnabled(false);   
        if (gestor.getCabezaMelodia() == null) {
            JOptionPane.showMessageDialog(this, "No hay melodías registradas en memoria.");

            DefaultTableModel modeloVacio = new DefaultTableModel(new String[]{"Nombre", "Estado"}, 0);
            tableMelodias.setModel(modeloVacio);

            return;
        }

        gestor.mostrarEnTabla(tableMelodias);

        System.out.println("Tabla de melodías actualizada desde los Nodos.");
    }

    private void leerNotas(String filename, File archivo, Melodia melodia) {
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            String notaExtraida = "";
            String figuraExtraida = "";
            int octavaExtraida = 0;

            while ((linea = br.readLine()) != null) {
                String limpia = linea.trim().replace("\"", "").replace(",", "").replace("{", "").replace("}", "");

                if (limpia.contains("nota :")) {
                    notaExtraida = limpia.split(":")[1].trim();
                } 
                else if (limpia.contains("figura :")) {
                    figuraExtraida = limpia.split(":")[1].trim();
                } 
                else if (limpia.contains("octava :")) {
                    octavaExtraida = Integer.parseInt(limpia.split(":")[1].trim());
                }

                if (linea.trim().startsWith("}") || linea.trim().startsWith("},")) {
                    if (!notaExtraida.isEmpty()) {
                        Nota notaEnum = Nota.valueOf(notaExtraida);
                        Figura figuraEnum = Figura.valueOf(figuraExtraida);

                        NotaMusical nuevaNota = new NotaMusical(filename, EstadoMelodia.CARGADA, notaEnum, figuraEnum, octavaExtraida);
                    
                        ges.cargarNotaEnMelodia(melodia, nuevaNota);

                        notaExtraida = "";
                        figuraExtraida = "";
                        octavaExtraida = 0;
                    }
                }
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error leyendo JSON multilínea: " + e.getMessage());
        }
        
    }
    private void btnReproducirMelodiaClick() {
        if (tableMelodias.getSelectedRow() >= 0) {
            String nombreMelodiaSeleccionada = (String) tableMelodias.getValueAt(tableMelodias.getSelectedRow(), 0);
            Melodia melodiaSeleccionada = gestor.buscarMelodia(nombreMelodiaSeleccionada);  
    
            if (melodiaSeleccionada != null) {
                ReproductorAudioMIDI.iniciarMelodia();
                NodoNota actual = melodiaSeleccionada.getCabezaNota();
                while (actual != null) {
                    ReproductorAudioMIDI.reproducirNota(actual.getNotaMusical());
                    actual = actual.getSiguiente();
                }
                ReproductorAudioMIDI.finalizarMelodia();
            } else {
                JOptionPane.showMessageDialog(this, "Error: No se encontró la melodía seleccionada.");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Debe seleccionar una Melodia para reproducir.");
        }
    }

    private void BtnGuardarNotaClick() {
        Melodia melodiaSeleccionada = gestor.buscarMelodia(nombreMelodiaSeleccionada); 
    
            if (melodiaSeleccionada != null) {
                GestorMelodias gestorM = new GestorMelodias();


                Melodia miMelodia = new Melodia("La Cucaracha", EstadoMelodia.CREADA);
                gestorM.registrarNuevaMelodia(miMelodia);

                JComboBox<Nota> cbNota = new JComboBox<>(Nota.values());
                JComboBox<Figura> cbFigura = new JComboBox<>(Figura.values());
                Integer[] octavas = {1, 2, 3, 4, 5, 6, 7, 8};
                JComboBox<Integer> cbOctava = new JComboBox<>(octavas);

                Object[] mensaje = {
                    "Seleccione la Nota:", cbNota,
                    "Seleccione la Figura:", cbFigura,
                    "Seleccione la Octava:", cbOctava
                };
            
                int opcion = JOptionPane.showConfirmDialog(null, mensaje, "Añadir Nueva Nota", JOptionPane.OK_CANCEL_OPTION);

                if (opcion == JOptionPane.OK_OPTION) {
                    Nota notaSel = (Nota) cbNota.getSelectedItem();
                    Figura figuraSel = (Figura) cbFigura.getSelectedItem();
                    int octavaSel = (int) cbOctava.getSelectedItem();
                
                    NotaMusical nuevaNota = new NotaMusical(nombreMelodiaSeleccionada, EstadoMelodia.MODIFICADA, notaSel, figuraSel, octavaSel);

                    Melodia seleccionada = gestor.buscarMelodia(nombreMelodiaSeleccionada);

                    if (seleccionada != null) {
                        ges.cargarNotaEnMelodia(seleccionada, nuevaNota);
                        ges.mostrarNotasEnTabla(seleccionada, tableMelodias);

                        JOptionPane.showMessageDialog(null, 
                            "Nota " + notaSel + " añadida correctamente al final de la lista ligada.");
                    }
                }
    
            } else {
                JOptionPane.showMessageDialog(this, "Error: No se encontró la melodía seleccionada.");
            }
               
    }



    private void BtnModificarNotaClick() {
        
        if (tableMelodias.getSelectedRow() >= 0) { 
            Melodia melodiaSeleccionada = gestor.buscarMelodia(nombreMelodiaSeleccionada);
            if (melodiaSeleccionada != null) {
                if (tableMelodias.getSelectedRow() >= 0) {
                    int filaNota = tableMelodias.getSelectedRow();
                    JComboBox<Nota> cbNota = new JComboBox<>(Nota.values());
                    JComboBox<Figura> cbFigura = new JComboBox<>(Figura.values());
                    Integer[] octavas = {1, 2, 3, 4, 5, 6, 7, 8};
                    JComboBox<Integer> cbOctava = new JComboBox<>(octavas);

                    cbNota.setSelectedItem(Nota.valueOf(tableMelodias.getValueAt(filaNota, 0).toString()));
                    cbFigura.setSelectedItem(Figura.valueOf(tableMelodias.getValueAt(filaNota, 1).toString()));
                    cbOctava.setSelectedItem(Integer.parseInt(tableMelodias.getValueAt(filaNota, 2).toString()));

                    Object[] mensaje = {
                        "Modificar Nota:", cbNota,
                        "Modificar Figura:", cbFigura,
                        "Modificar Octava:", cbOctava
                    };

                    int opcion = JOptionPane.showConfirmDialog(null, mensaje, "Modificar Nota Existente", JOptionPane.OK_CANCEL_OPTION);

                    if (opcion == JOptionPane.OK_OPTION) {
                        Nota nuevaNota = (Nota) cbNota.getSelectedItem();
                        Figura nuevaFigura = (Figura) cbFigura.getSelectedItem();
                        int nuevaOctava = (int) cbOctava.getSelectedItem();

                        ges.modificarNotaEnPosicion(melodiaSeleccionada, filaNota, nuevaNota, nuevaFigura, nuevaOctava);

                        ges.mostrarNotasEnTabla(melodiaSeleccionada, tableMelodias);
                
                        JOptionPane.showMessageDialog(null, "Nota modificada correctamente en la lista ligada.");
                    } else {
                        JOptionPane.showMessageDialog(null, "Debe seleccionar una Nota para modificar.");
                    }
                } 
            }else {
                JOptionPane.showMessageDialog(null, "Debe seleccionar una Nota para modificar.");
            }
        }else {
                JOptionPane.showMessageDialog(null, "Debe seleccionar una Melodia para modificar una nota.");
        }
    }

    private void BtnEliminarNotaClick() {
        Melodia melodiaSeleccionada = gestor.buscarMelodia(nombreMelodiaSeleccionada);
        if  (melodiaSeleccionada != null) {

            int filaNota = tableMelodias.getSelectedRow();
            if (filaNota > 0) {
            
                int confirmar = JOptionPane.showConfirmDialog(this, 
                "¿Está seguro de eliminar esta nota?", "Confirmar eliminación", 
                JOptionPane.YES_NO_OPTION);

                if (confirmar == JOptionPane.YES_OPTION) {
                    ges.eliminarNotaEnPosicion(melodiaSeleccionada, filaNota);

                    ges.mostrarNotasEnTabla(melodiaSeleccionada, tableMelodias);
            
                    JOptionPane.showMessageDialog(this, "Nota eliminada y memoria dinamica actualizada.");
                } 
            }
        } else {
            JOptionPane.showMessageDialog(null, "Debe seleccionar una Melodia para eliminar una nota.");
        }
    }    

}