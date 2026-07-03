package logica;

import java.util.List;

/**
 * Interfaz que define el contrato para las diferentes estrategias 
 * de ordenamiento de la colección de cartas.
 */
public interface EstrategiaOrden {

    /**
     * Ordena una lista de cartas mutando su orden interno o devolviendo el orden deseado.
     * * @param cartas La lista de cartas que se desea ordenar.
     */
    void ordenar(List<Carta> cartas);
}