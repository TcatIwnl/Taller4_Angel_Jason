package logica;

/**
 * Clase abstracta que representa una Carta genérica en el juego de Pokémon TCG.
 * Contiene los atributos comunes compartidos por todos los tipos de cartas.
 */
public abstract class Carta {
    private String nombre;
    private int rareza;
    private String tipo;

    /**
     * Constructor de la clase Carta.
     * * @param nombre El nombre de la carta.
     * @param rareza El nivel de rareza de la carta (mayor es mejor).
     * @param tipo El tipo de la carta (Pokemon, Item, Supporter, Energy).
     */
    public Carta(String nombre, int rareza, String tipo) {
        this.nombre = nombre;
        this.rareza = rareza;
        this.tipo = tipo;
    }

    // Getters y Setters

    /**
     * Obtiene el nombre de la carta.
     * @return El nombre de la carta.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre de la carta.
     * @param nombre El nuevo nombre de la carta.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene la rareza de la carta.
     * @return La rareza de la carta.
     */
    public int getRareza() {
        return rareza;
    }

    /**
     * Establece la rareza de la carta.
     * @param rareza La nueva rareza de la carta.
     */
    public void setRareza(int rareza) {
        this.rareza = rareza;
    }

    /**
     * Obtiene el tipo de la carta.
     * @return El tipo de la carta.
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * Establece el tipo de la carta.
     * @param tipo El nuevo tipo de la carta.
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
    /**
     * Método de aceptación que permite a un visitante procesar esta carta.
     * * @param visitor El visitante que operará sobre la carta.
     * @return El resultado entero de la operación ejecutada por el visitante.
     */
    public abstract int accept(CartaVisitor visitor);
    
    /**
     * Genera la representación en texto de la carta con el formato requerido para el archivo.
     * @return Una cadena de texto con los atributos separados por punto y coma.
     */
    public abstract String generarLineaArchivo();
}