package logica;

/**
 * Clase que representa una carta de tipo Item.
 * Hereda de la clase abstracta Carta.
 */
public class Item extends Carta {
    private int bonificacion;

    /**
     * Constructor de la clase Item.
     * * @param nombre El nombre del Item.
     * @param rareza La rareza de la carta.
     * @param tipo El tipo de carta (usualmente "Item").
     * @param bonificacion El valor de la bonificación otorgada por el Item.
     */
    public Item(String nombre, int rareza, String tipo, int bonificacion) {
        super(nombre, rareza, tipo);
        this.bonificacion = bonificacion;
    }

    public int getBonificacion() {
        return bonificacion;
    }

    public void setBonificacion(int bonificacion) {
        this.bonificacion = bonificacion;
    }
    
    @Override
    public int accept(CartaVisitor visitor) {
        return visitor.visitar(this);
    }
    
    @Override
    public String generarLineaArchivo() {
        return getNombre() + ";" + getRareza() + ";" + getTipo() + ";" + bonificacion;
    }
}