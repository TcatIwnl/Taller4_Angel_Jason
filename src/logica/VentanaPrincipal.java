package logica;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

/**
 * Ventana principal de la aplicación que contiene las pestañas de administración
 * y visualización de la colección de cartas de Pokémon TCG.
 */
public class VentanaPrincipal extends JFrame {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Sistema sistema;
    private DefaultListModel<String> modeloLista;
    private JList<String> listaCartas;

    /**
     * Constructor que inicializa la interfaz gráfica y la enlaza con la lógica.
     * @param sistema La instancia del sistema central.
     */
    public VentanaPrincipal(Sistema sistema) {
        this.sistema = sistema;
        setTitle("Gestor de Cartas Pokémon TCG");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Administración", crearPanelAdmin());
        tabbedPane.addTab("Ver Colección", crearPanelColeccion());

        add(tabbedPane);
    }

    /**
     * Crea y configura el panel de administración (Pestaña 1).
     * @return El panel contenedor de las herramientas CRUD.
     */
    private JPanel crearPanelAdmin() {
        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField txtNombre = new JTextField();
        JTextField txtRareza = new JTextField();
        JTextField txtTipo = new JTextField();
        JTextField txtExtra = new JTextField(); 

        panel.add(new JLabel("Nombre de la Carta:"));
        panel.add(txtNombre);
        panel.add(new JLabel("Rareza:"));
        panel.add(txtRareza);
        panel.add(new JLabel("Tipo (Pokemon, Item, Supporter, Energy):"));
        panel.add(txtTipo);
        panel.add(new JLabel("Atributos Extra (separados por coma):"));
        panel.add(txtExtra);

        JButton btnAgregar = new JButton("Agregar Carta");
        JButton btnModificar = new JButton("Modificar Carta");
        JButton btnEliminar = new JButton("Eliminar Carta");

        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String[] extras = txtExtra.getText().split(",");
                    Carta nueva = CartaFactory.crearCarta(txtNombre.getText(), txtRareza.getText(), txtTipo.getText(), extras);
                    if (nueva != null && sistema.agregarCarta(nueva)) {
                        JOptionPane.showMessageDialog(null, "Carta agregada exitosamente.");
                        Main.guardarCartas(sistema, "Sobres.txt");
                        actualizarLista();
                    } else {
                        JOptionPane.showMessageDialog(null, "Error al crear la carta. Verifique los datos.");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error procesando la solicitud.");
                }
            }
        });

        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (sistema.eliminarCarta(txtNombre.getText())) {
                    JOptionPane.showMessageDialog(null, "Carta eliminada.");
                    Main.guardarCartas(sistema, "Sobres.txt");
                    actualizarLista();
                } else {
                    JOptionPane.showMessageDialog(null, "Carta no encontrada.");
                }
            }
        });
        
        btnModificar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    // 1. Obtenemos el nombre
                    String nombreCarta = txtNombre.getText().trim();
                    
                    // 2. Procesamos y parseamos los datos a tipos adecuados (Integer si es número, String si no)
                    String[] extrasStr = txtExtra.getText().split(",");
                    Object[] extras = new Object[extrasStr.length];
                    
                    for (int i = 0; i < extrasStr.length; i++) {
                        String dato = extrasStr[i].trim();
                        try {
                            // Intentamos convertir a número
                            extras[i] = Integer.parseInt(dato);
                        } catch (NumberFormatException nfe) {
                            // Si no es número, lo dejamos como String
                            extras[i] = dato;
                        }
                    }

                    // 3. Llamamos al método que ya existe en tu interfaz Sistema
                    if (sistema.modificarCarta(nombreCarta, extras)) {
                        
                        // 4. Persistimos usando el método estático que YA EXISTE en Main
                        Main.guardarCartas(sistema, "Sobres.txt");
                        
                        actualizarLista();
                        JOptionPane.showMessageDialog(null, "Carta modificada exitosamente.");
                    } else {
                        JOptionPane.showMessageDialog(null, "No se encontró la carta o los datos son inválidos.");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error en los datos de entrada: " + ex.getMessage());
                }
            }
        });
        
        panel.add(btnAgregar);
        panel.add(btnModificar);
        panel.add(btnEliminar);

        return panel;
    }

    /**
     * Crea y configura el panel de la colección (Pestaña 2).
     * @return El panel contenedor de la lista y opciones de ordenamiento.
     */
    private JPanel crearPanelColeccion() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JPanel panelSuperior = new JPanel();
        String[] opcionesSort = {"Ordenar por Rareza", "Ordenar por Nombre", "Ordenar por Poder"};
        JComboBox<String> comboSort = new JComboBox<>(opcionesSort);
        JButton btnOrdenar = new JButton("Ordenar");
        
        panelSuperior.add(new JLabel("Criterio:"));
        panelSuperior.add(comboSort);
        panelSuperior.add(btnOrdenar);
        
        modeloLista = new DefaultListModel<>();
        listaCartas = new JList<>(modeloLista);
        actualizarLista();

        listaCartas.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int index = listaCartas.getSelectedIndex();
                    if (index != -1) {
                        List<Carta> coleccion = sistema.obtenerColeccion();
                        Carta seleccionada = coleccion.get(index);
                        DialogoCarta dialogo = new DialogoCarta(VentanaPrincipal.this, seleccionada);
                        dialogo.setVisible(true);
                    }
                }
            }
        });

        btnOrdenar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int seleccion = comboSort.getSelectedIndex();
                List<Carta> coleccion = sistema.obtenerColeccion();
                
                if (seleccion == 0) {
                    sistema.ordenarColeccion(coleccion, new OrdenPorRareza());
                } else if (seleccion == 1) {
                    sistema.ordenarColeccion(coleccion, new OrdenPorNombre());
                } else if (seleccion == 2) {
                    sistema.ordenarColeccion(coleccion, new OrdenPorPoder());
                }
                
                modeloLista.clear();
                for (Carta c : coleccion) {
                    modeloLista.addElement(c.getNombre() + " - " + c.getTipo());
                }
            }
        });

        panel.add(panelSuperior, BorderLayout.NORTH);
        panel.add(new JScrollPane(listaCartas), BorderLayout.CENTER);

        return panel;
    }

    /**
     * Refresca el modelo de la lista visual para reflejar el estado actual del sistema.
     */
    private void actualizarLista() {
        modeloLista.clear();
        for (Carta c : sistema.obtenerColeccion()) {
            modeloLista.addElement(c.getNombre() + " - " + c.getTipo());
        }
    }
}
