package logica;

import java.util.List;

/**
 * Interfaz que define las operaciones del sistema de gestión de cartas de Pokémon TCG.
 */
public interface Sistema {

    /**
     * Agrega una nueva carta a la colección.
     * * @param carta La carta que se desea registrar.
     * @return true si la carta fue agregada con éxito, false en caso contrario.
     */
    boolean agregarCarta(Carta carta);

    /**
     * Elimina una carta de la colección según su nombre de forma exacta.
     * * @param nombre El nombre de la carta a eliminar.
     * @return true si la carta fue encontrada y removida, false en caso contrario.
     */
    boolean eliminarCarta(String nombre);

    /**
     * Modifica los atributos específicos de una carta existente.
     * * @param nombre El nombre de la carta que se desea modificar.
     * @param nuevosAtributos Arreglo con los nuevos valores de los campos editables.
     * @return true si la modificación se realizó correctamente, false en caso contrario.
     */
    boolean modificarCarta(String nombre, Object[] nuevosAtributos);

    /**
     * Obtiene la lista completa de cartas registradas en la colección actual.
     * * @return Una lista dinámica conteniendo los objetos de tipo Carta.
     */
    List<Carta> obtenerColeccion();
    
    /**
     * Ordena la lista de cartas recibida utilizando una estrategia de ordenamiento específica.
     * * @param cartas La lista de cartas a ordenar.
     * @param estrategia La estrategia de ordenamiento que se desea aplicar.
     */
    void ordenarColeccion(List<Carta> cartas, EstrategiaOrden estrategia);
}
