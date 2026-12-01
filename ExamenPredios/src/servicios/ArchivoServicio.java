package servicios;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Collectors;

/** Lectura de archivos planos. */
public class ArchivoServicio {

    /** Lee todas las líneas de un flujo (UTF-8). */
    public static List<String> leerLineas(InputStream entrada) throws Exception {
        try (var lector = new BufferedReader(new InputStreamReader(entrada, StandardCharsets.UTF_8))) {
            return lector.lines().collect(Collectors.toList());
        }
    }
}
