package logica;

/**
 * Interfaz que define el comportamiento de un Visitor capaz de operar 
 * sobre las distintas subclases de la jerarquía de Carta.
 */
public interface CartaVisitor {

    /**
     * Realiza una operación específica al visitar una carta de tipo Pokémon.
     * * @param pokemon La instancia de Pokémon visitada.
     * @return Un valor entero resultante del cálculo u operación.
     */
    int visitar(Pokemon pokemon);

    /**
     * Realiza una operación específica al visitar una carta de tipo Item.
     * * @param item La instancia de Item visitada.
     * @return Un valor entero resultante del cálculo u operación.
     */
    int visitar(Item item);

    /**
     * Realiza una operación específica al visitar una carta de tipo Supporter.
     * * @param supporter La instancia de Supporter visitada.
     * @return Un valor entero resultante del cálculo u operación.
     */
    int visitar(Supporter supporter);

    /**
     * Realiza una operación específica al visitar una carta de tipo Energy.
     * * @param energy La instancia de Energy visitada.
     * @return Un valor entero resultante del cálculo u operación.
     */
    int visitar(Energy energy);
}
