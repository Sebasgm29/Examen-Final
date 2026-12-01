package servicios;

import java.util.List;
import modelos.Predio;

/** Búsqueda binaria sobre una lista ordenada por la columna de búsqueda. */
public class BusquedaServicio {

    /** Rango de filas encontradas [primera, ultima]. Si no hay coincidencias, cantidad() es 0. */
    public record Rango(int primera, int ultima) {
        public int cantidad() {
            return ultima - primera + 1;
        }
    }

    /**
     * Busca todas las filas cuyo valor en la columna EMPIEZA con el texto digitado.
     * Como la lista está ordenada, todas las coincidencias quedan una al lado de la otra.
     * 1. Búsqueda binaria de la primera fila con valor >= texto.
     * 2. Desde ahí se avanza mientras el valor siga empezando con el texto.
     */
    public static Rango buscarPorPrefijo(List<Predio> ordenados, int columna, String texto) {
        int primera = buscarPrimeraPosicion(ordenados, columna, texto);
        int ultima = primera - 1;
        while (ultima + 1 < ordenados.size()
                && ordenados.get(ultima + 1).getValor(columna).startsWith(texto)) {
            ultima++;
        }
        return new Rango(primera, ultima);
    }

    /** Búsqueda binaria: índice de la primera fila cuyo valor es mayor o igual al texto. */
    private static int buscarPrimeraPosicion(List<Predio> ordenados, int columna, String texto) {
        int bajo = 0;
        int alto = ordenados.size();
        while (bajo < alto) {
            int medio = (bajo + alto) / 2;
            if (ordenados.get(medio).getValor(columna).compareTo(texto) < 0) {
                bajo = medio + 1;
            } else {
                alto = medio;
            }
        }
        return bajo;
    }
}
