package logica;

/**
 * Fábrica encargada de la creación y encapsulamiento de las instancias de los 
 * diferentes tipos de cartas según los parámetros proporcionados.
 */
public class CartaFactory {

    /**
     * Crea un objeto de tipo Carta basado en los parámetros especificados.
     * * @param nombre El nombre de la carta.
     * @param rarezaStr La rareza de la carta en formato String.
     * @param tipo El tipo específico (Pokemon, Item, Supporter, Energy).
     * @param datosAdicionales Arreglo con los atributos variables que dependen del tipo de carta.
     * @return Una instancia concreta de la subclase de Carta correspondiente, o null si ocurre un error o el tipo no es válido.
     */
    public static Carta crearCarta(String nombre, String rarezaStr, String tipo, String[] datosAdicionales) {
        try {
            int rareza = Integer.parseInt(rarezaStr);

            if (tipo.equalsIgnoreCase("Pokemon")) {
                int dano = Integer.parseInt(datosAdicionales[0]);
                int cantEnergias = Integer.parseInt(datosAdicionales[1]);
                return new Pokemon(nombre, rareza, tipo, dano, cantEnergias);
            } 
            
            if (tipo.equalsIgnoreCase("Item")) {
                int bonificacion = Integer.parseInt(datosAdicionales[0]);
                return new Item(nombre, rareza, tipo, bonificacion);
            } 
            
            if (tipo.equalsIgnoreCase("Supporter")) {
                int efectosPorTurno = Integer.parseInt(datosAdicionales[0]);
                return new Supporter(nombre, rareza, tipo, efectosPorTurno);
            } 
            
            if (tipo.equalsIgnoreCase("Energy")) {
                String elemento = datosAdicionales[0];
                return new Energy(nombre, rareza, tipo, elemento);
            }

        } catch (Exception e) {
            return null;
        }

        return null;
    }
}