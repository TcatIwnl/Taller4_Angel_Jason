package logica;

import java.util.List;

/**
 * Estrategia concreta que ordena las cartas por su poder calculado dinámicamente 
 * a través del visitante de forma descendente mediante un algoritmo manual.
 */
public class OrdenPorPoder implements EstrategiaOrden {

    @Override
    public void ordenar(List<Carta> cartas) {
        CalculadorPoderVisitor calculador = new CalculadorPoderVisitor();
        int n = cartas.size();
        
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                int poder1 = cartas.get(j).accept(calculador);
                int poder2 = cartas.get(j + 1).accept(calculador);
                
                if (poder1 < poder2) {
                    Carta temp = cartas.get(j);
                    cartas.set(j, cartas.get(j + 1));
                    cartas.set(j + 1, temp);
                }
            }
        }
    }
}