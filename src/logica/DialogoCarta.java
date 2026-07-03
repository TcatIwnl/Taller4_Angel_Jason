package logica;

import javax.swing.*;
import java.awt.*;
import java.io.File;

/**
 * Cuadro de diálogo que muestra la vista ampliada de una carta específica,
 * incluyendo su imagen, atributos y poder calculado dinámicamente.
 */
public class DialogoCarta extends JDialog {

    /**
     * Constructor de la vista ampliada de la carta.
     * @param parent El frame padre sobre el cual se centra el diálogo.
     * @param carta La carta cuyos detalles se van a visualizar.
     */
    public DialogoCarta(JFrame parent, Carta carta) {
        super(parent, "Detalles de Carta: " + carta.getNombre(), true);
        setSize(400, 500);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        JPanel panelDatos = new JPanel(new GridLayout(0, 1));
        panelDatos.add(new JLabel("Nombre: " + carta.getNombre()));
        panelDatos.add(new JLabel("Rareza: " + carta.getRareza()));
        panelDatos.add(new JLabel("Tipo: " + carta.getTipo()));

        CalculadorPoderVisitor calculador = new CalculadorPoderVisitor();
        int poder = carta.accept(calculador);
        panelDatos.add(new JLabel("Poder Calculado: " + poder));

        add(panelDatos, BorderLayout.SOUTH);

        JLabel labelImagen = new JLabel();
        labelImagen.setHorizontalAlignment(SwingConstants.CENTER);
        
        try {
            String rutaImagen = carta.getNombre() + ".png";
            File archivoImagen = new File(rutaImagen);
            
            if (!archivoImagen.exists()) {
                rutaImagen = "default.png"; 
            }
            
            ImageIcon icono = new ImageIcon(rutaImagen);
            Image imagenEscalada = icono.getImage().getScaledInstance(250, 350, Image.SCALE_SMOOTH);
            labelImagen.setIcon(new ImageIcon(imagenEscalada));
        } catch (Exception e) {
            labelImagen.setText("Imagen no disponible");
        }

        add(labelImagen, BorderLayout.CENTER);
    }
}