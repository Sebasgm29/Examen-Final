package servicios;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import modelos.Predio;

/** Mantiene la lista de predios y se encarga de cargarla desde el archivo plano. */
public class PredioServicio {

    private List<Predio> predios = new ArrayList<>();

    public List<Predio> getPredios() {
        return predios;
    }

    /** Carga los predios desde el archivo plano (la primera línea es el encabezado). */
    public void cargar(InputStream entrada) throws Exception {
        var lineas = ArchivoServicio.leerLineas(entrada);
        predios = new ArrayList<>(lineas.size());
        for (int i = 1; i < lineas.size(); i++) {
            var predio = convertirLinea(lineas.get(i));
            if (predio != null) {
                predios.add(predio);
            }
        }
    }

    /**
     * Convierte una línea "npn,municipio,direccion,ficha" en un Predio.
     * La dirección puede contener comas, por eso se toman: los dos primeros campos
     * al inicio, la ficha al final y todo lo que queda en medio es la dirección.
     */
    static Predio convertirLinea(String linea) {
        if (linea == null || linea.isBlank()) {
            return null;
        }
        int coma1 = linea.indexOf(',');
        int coma2 = coma1 < 0 ? -1 : linea.indexOf(',', coma1 + 1);
        int comaUltima = linea.lastIndexOf(',');
        if (coma1 < 0 || coma2 < 0 || comaUltima < coma2) {
            return null; // línea con menos de 4 campos
        }
        String npn = linea.substring(0, coma1).trim();
        String municipio = linea.substring(coma1 + 1, coma2).trim();
        String direccion = linea.substring(coma2 + 1, comaUltima).trim();
        String ficha = linea.substring(comaUltima + 1).trim();
        return new Predio(npn, municipio, direccion, ficha);
    }
}
