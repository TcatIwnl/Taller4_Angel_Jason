package logica;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementación concreta de la interfaz Sistema que incorpora el patrón Singleton
 * para asegurar una única instancia central de la lógica del negocio.
 */
public class SistemaImpl implements Sistema {

    private static SistemaImpl instancia;
    private final List<Carta> coleccion;

    /**
     * Constructor privado para prevenir la instanciación externa directa.
     */
    private SistemaImpl() {
        this.coleccion = new ArrayList<>();
    }

    /**
     * Obtiene la única instancia activa de SistemaImpl, creándola si no existe.
     * * @return La instancia única del sistema.
     */
    public static SistemaImpl getInstancia() {
        if (instancia == null) {
            instancia = new SistemaImpl();
        }
        return instancia;
    }

    @Override
    public boolean agregarCarta(Carta carta) {
        if (carta != null) {
            return coleccion.add(carta);
        }
        return false;
    }

    @Override
    public boolean eliminarCarta(String nombre) {
        for (Carta carta : coleccion) {
            if (carta.getNombre().equalsIgnoreCase(nombre)) {
                return coleccion.remove(carta);
            }
        }
        return false;
    }

    @Override
    public boolean modificarCarta(String nombre, Object[] nuevosAtributos) {
        for (Carta carta : coleccion) {
            if (carta.getNombre().equalsIgnoreCase(nombre)) {
                if (carta instanceof Pokemon && nuevosAtributos.length >= 2) {
                    Pokemon p = (Pokemon) carta;
                    p.setDano((int) nuevosAtributos[0]);
                    p.setCantEnergias((int) nuevosAtributos[1]);
                    return true;
                } else if (carta instanceof Item && nuevosAtributos.length >= 1) {
                    Item i = (Item) carta;
                    i.setBonificacion((int) nuevosAtributos[0]);
                    return true;
                } else if (carta instanceof Supporter && nuevosAtributos.length >= 1) {
                    Supporter s = (Supporter) carta;
                    s.setEfectosPorTurno((int) nuevosAtributos[0]);
                    return true;
                } else if (carta instanceof Energy && nuevosAtributos.length >= 1) {
                    Energy e = (Energy) carta;
                    e.setElemento((String) nuevosAtributos[0]);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public List<Carta> obtenerColeccion() {
        return new ArrayList<>(this.coleccion);
    }
    
    @Override
    public void ordenarColeccion(List<Carta> cartas, EstrategiaOrden estrategia) {
        if (estrategia != null && cartas != null) {
            estrategia.ordenar(cartas);
        }
    }
}