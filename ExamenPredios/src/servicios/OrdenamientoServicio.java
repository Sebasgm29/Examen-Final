package servicios;

import java.util.Comparator;
import java.util.List;
import modelos.Predio;

/** Ordenamiento por Mezcla (MergeSort), un algoritmo recursivo. */
public class OrdenamientoServicio {

    /** Ordena la lista por la columna indicada. */
    public static void ordenarPorColumna(List<Predio> predios, int columna) {
        Comparator<Predio> criterio = Comparator.comparing(p -> p.getValor(columna));
        var auxiliar = new Predio[predios.size()];
        ordenarMezcla(predios, 0, predios.size() - 1, criterio, auxiliar);
    }

    private static void ordenarMezcla(List<Predio> lista, int inicio, int fin,
                                      Comparator<Predio> criterio, Predio[] auxiliar) {
        if (inicio >= fin) { // caso base: 0 o 1 elemento ya está ordenado
            return;
        }
        int medio = (inicio + fin) / 2;
        ordenarMezcla(lista, inicio, medio, criterio, auxiliar);
        ordenarMezcla(lista, medio + 1, fin, criterio, auxiliar);
        mezclar(lista, inicio, medio, fin, criterio, auxiliar);
    }

    /** Une dos mitades ya ordenadas: [inicio..medio] y [medio+1..fin]. */
    private static void mezclar(List<Predio> lista, int inicio, int medio, int fin,
                                Comparator<Predio> criterio, Predio[] auxiliar) {
        int izquierda = inicio;
        int derecha = medio + 1;
        int destino = inicio;
        while (izquierda <= medio && derecha <= fin) {
            if (criterio.compare(lista.get(izquierda), lista.get(derecha)) <= 0) {
                auxiliar[destino++] = lista.get(izquierda++);
            } else {
                auxiliar[destino++] = lista.get(derecha++);
            }
        }
        while (izquierda <= medio) {
            auxiliar[destino++] = lista.get(izquierda++);
        }
        while (derecha <= fin) {
            auxiliar[destino++] = lista.get(derecha++);
        }
        for (int i = inicio; i <= fin; i++) {
            lista.set(i, auxiliar[i]);
        }
    }
}
