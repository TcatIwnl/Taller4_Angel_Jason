package logica;

/**
 * Implementación concreta de CartaVisitor encargada de calcular de forma exacta 
 * el poder de cada carta según sus atributos específicos y las fórmulas dadas.
 */
public class CalculadorPoderVisitor implements CartaVisitor {

    @Override
    public int visitar(Pokemon pokemon) {
        if (pokemon.getCantEnergias() == 0) {
            return 0;
        }
        return (pokemon.getDano() / pokemon.getCantEnergias()) * 100;
    }

    @Override
    public int visitar(Item item) {
        return item.getBonificacion() * 20;
    }

    @Override
    public int visitar(Supporter supporter) {
        return supporter.getEfectosPorTurno() * 50; 
    }

    @Override
    public int visitar(Energy energy) {
        return 1;
    }
}