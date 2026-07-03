package logica;

/**
 * Clase que representa una carta de tipo Energy (Energía).
 * Hereda de la clase abstracta Carta.
 */
public class Energy extends Carta {
    private String elemento;

    /**
     * Constructor de la clase Energy.
     * * @param nombre El nombre de la carta de Energía.
     * @param rareza La rareza de la carta.
     * @param tipo El tipo de carta (usualmente "Energy").
     * @param elemento El elemento de la energía (ej. Fuego, Agua, Lucha).
     */
    public Energy(String nombre, int rareza, String tipo, String elemento) {
        super(nombre, rareza, tipo);
        this.elemento = elemento;
    }

    public String getElemento() {
        return elemento;
    }

    public void setElemento(String elemento) {
        this.elemento = elemento;
    }
    
    @Override
    public int accept(CartaVisitor visitor) {
        return visitor.visitar(this);
    }
    
    @Override
    public String generarLineaArchivo() {
        return getNombre() + ";" + getRareza() + ";" + getTipo() + ";" + elemento;
    }
}
