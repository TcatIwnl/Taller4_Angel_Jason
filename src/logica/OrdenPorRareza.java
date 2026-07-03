package logica;

import java.util.List;

/**
 * Estrategia concreta que ordena las cartas por su nivel de rareza 
 * de forma descendente mediante un algoritmo de ordenamiento manual.
 */
public class OrdenPorRareza implements EstrategiaOrden {

    @Override
    public void ordenar(List<Carta> cartas) {
        int n = cartas.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (cartas.get(j).getRareza() < cartas.get(j + 1).getRareza()) {
                    Carta temp = cartas.get(j);
                    cartas.set(j, cartas.get(j + 1));
                    cartas.set(j + 1, temp);
                }
            }
        }
    }
}