package logica;

/**
 * Clase que representa una carta de tipo Pokémon.
 * Hereda de la clase abstracta Carta.
 */
public class Pokemon extends Carta {
    private int dano;
    private int cantEnergias;

    /**
     * Constructor de la clase Pokemon.
     * * @param nombre El nombre del Pokémon.
     * @param rareza La rareza de la carta.
     * @param tipo El tipo de carta (usualmente "Pokemon").
     * @param dano El daño que puede infligir el Pokémon.
     * @param cantEnergias La cantidad de energías necesarias para atacar.
     */
    public Pokemon(String nombre, int rareza, String tipo, int dano, int cantEnergias) {
        super(nombre, rareza, tipo);
        this.dano = dano;
        this.cantEnergias = cantEnergias;
    }

    public int getDano() {
        return dano;
    }

    public void setDano(int dano) {
        this.dano = dano;
    }

    public int getCantEnergias() {
        return cantEnergias;
    }

    public void setCantEnergias(int cantEnergias) {
        this.cantEnergias = cantEnergias;
    }
    
    @Override
    public int accept(CartaVisitor visitor) {
        return visitor.visitar(this);
    }
    
    @Override
    public String generarLineaArchivo() {
        return getNombre() + ";" + getRareza() + ";" + getTipo() + ";" + dano + ";" + cantEnergias;
    }
}