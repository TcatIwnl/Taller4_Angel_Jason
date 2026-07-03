package logica;

/**
 * Clase que representa una carta de tipo Supporter.
 * Hereda de la clase abstracta Carta.
 */
public class Supporter extends Carta {
    private int efectosPorTurno;

    /**
     * Constructor de la clase Supporter.
     * * @param nombre El nombre del Supporter.
     * @param rareza La rareza de la carta.
     * @param tipo El tipo de carta (usualmente "Supporter").
     * @param efectosPorTurno La cantidad de efectos aplicados por turno.
     */
    public Supporter(String nombre, int rareza, String tipo, int efectosPorTurno) {
        super(nombre, rareza, tipo);
        this.efectosPorTurno = efectosPorTurno;
    }

    public int getEfectosPorTurno() {
        return efectosPorTurno;
    }

    public void setEfectosPorTurno(int efectosPorTurno) {
        this.efectosPorTurno = efectosPorTurno;
    }
    
    @Override
    public int accept(CartaVisitor visitor) {
        return visitor.visitar(this);
    }
    
    @Override
    public String generarLineaArchivo() {
        return getNombre() + ";" + getRareza() + ";" + getTipo() + ";" + efectosPorTurno;
    }
}