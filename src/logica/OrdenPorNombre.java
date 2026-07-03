package logica;

import java.util.List;

/**
 * Estrategia concreta que ordena las cartas alfabéticamente por su nombre
 * mediante un algoritmo de ordenamiento manual.
 */
public class OrdenPorNombre implements EstrategiaOrden {

    @Override
    public void ordenar(List<Carta> cartas) {
        int n = cartas.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (cartas.get(j).getNombre().compareToIgnoreCase(cartas.get(j + 1).getNombre()) > 0) {
                    Carta temp = cartas.get(j);
                    cartas.set(j, cartas.get(j + 1));
                    cartas.set(j + 1, temp);
                }
            }
        }
    }
}