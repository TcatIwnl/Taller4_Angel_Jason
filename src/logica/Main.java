package logica;

//Angel Eduardo Olivares Flores
//22.338.590-7 / ICCI
//Jason Alexander Tapia Castro
//22.382.028-K / ICCI

import java.io.File;
import java.util.Scanner;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.List;

/**
 * Clase principal que actúa como punto de entrada de la aplicación.
 * Se encarga de inicializar el sistema y cargar los datos persistentes iniciales.
 */
public class Main {

	/**
     * Método principal que arranca el programa.
     * @param args Argumentos de línea de comandos.
     */
    public static void main(String[] args) {
        Sistema sistema = SistemaImpl.getInstancia();
        cargarCartas(sistema, "Sobres.txt");
        
        // Levantar la Interfaz Gráfica
        VentanaPrincipal ventana = new VentanaPrincipal(sistema);
        ventana.setVisible(true);
    }

    /**
     * Lee el archivo de texto especificado y carga las cartas en el sistema.
     * @param sistema La instancia del sistema donde se registrarán las cartas.
     * @param rutaArchivo La ruta del archivo de texto a leer.
     */
    public static void cargarCartas(Sistema sistema, String rutaArchivo) {
        try {
            File file = new File(rutaArchivo);
            Scanner lector = new Scanner(file);

            while (lector.hasNextLine()) {
                String linea = lector.nextLine();
                
                if (!linea.trim().isEmpty()) {
                    String[] partes = linea.split(";");
                    
                    String nombre = partes[0];
                    String rareza = partes[1];
                    String tipo = partes[2];
                    
                    String[] datosAdicionales = new String[partes.length - 3];
                    for (int i = 3; i < partes.length; i++) {
                        datosAdicionales[i - 3] = partes[i];
                    }
                    
                    Carta nuevaCarta = CartaFactory.crearCarta(nombre, rareza, tipo, datosAdicionales);
                    
                    if (nuevaCarta != null) {
                        sistema.agregarCarta(nuevaCarta);
                    }
                }
            }

            lector.close();

        } catch (Exception e) {
            System.out.println("Error en la lectura del archivo de sobres.");
        }
    }
    
    /**
     * Guarda la colección actual de cartas del sistema de vuelta en el archivo de texto.
     * @param sistema La instancia del sistema que contiene las cartas.
     * @param rutaArchivo La ruta del archivo de texto a escribir.
     */
    public static void guardarCartas(Sistema sistema, String rutaArchivo) {
        try {
            BufferedWriter escritor = new BufferedWriter(new FileWriter(rutaArchivo));
            List<Carta> coleccion = sistema.obtenerColeccion();
            
            for (Carta carta : coleccion) {
                escritor.write(carta.generarLineaArchivo());
                escritor.newLine();
            }
            
            escritor.close();
        } catch (Exception e) {
            System.out.println("Error al escribir en el archivo de sobres.");
        }
    }
}
