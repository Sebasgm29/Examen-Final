package controladores;

import javax.swing.JOptionPane;
import modelos.Predio;
import servicios.BusquedaServicio;
import servicios.CronometroServicio;
import servicios.OrdenamientoServicio;
import servicios.PredioServicio;
import vistas.PredioVista;

/** Conecta la vista con los servicios. */
public class PredioControlador {

    private static final String ARCHIVO = "/datos/predios.csv";

    private final PredioVista vista;
    private final PredioServicio predioServicio = new PredioServicio();
    private final CronometroServicio cronometro = new CronometroServicio();

    public PredioControlador(PredioVista vista) {
        this.vista = vista;
        this.vista.setBuscar(evento -> buscar());
        cargarDatos();
    }

    private void cargarDatos() {
        try (var entrada = abrirArchivo()) {
            predioServicio.cargar(entrada);
            mostrarLista();
            vista.setResultado(predioServicio.getPredios().size() + " predios cargados (sin ordenar).");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "No se pudo cargar el archivo de datos: " + e.getMessage());
        }
    }

    private java.io.InputStream abrirArchivo() throws Exception {
        var recurso = getClass().getResourceAsStream(ARCHIVO);
        if (recurso != null) {
            return recurso;
        }
        // si no está como recurso del proyecto, se busca en la carpeta de ejecución
        return new java.io.FileInputStream(System.getProperty("user.dir") + "/src" + ARCHIVO);
    }

    private void buscar() {
        String texto = vista.getTextoBusqueda().trim().toUpperCase();
        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Digite el texto a buscar.");
            return;
        }
        int columna = vista.getColumna();
        var predios = predioServicio.getPredios();

        // el cronómetro cubre toda la búsqueda: ordenar + búsqueda binaria
        cronometro.iniciar();
        OrdenamientoServicio.ordenarPorColumna(predios, columna);
        var rango = BusquedaServicio.buscarPorPrefijo(predios, columna, texto);
        vista.setTiempo(cronometro.getTexto());

        mostrarLista();
        mostrarResultado(rango, columna, texto);
    }

    private void mostrarResultado(BusquedaServicio.Rango rango, int columna, String texto) {
        if (rango.cantidad() == 0) {
            vista.limpiarSeleccion();
            vista.setResultado("Sin coincidencias para \"" + texto + "\" en " + Predio.COLUMNAS[columna] + ".");
        } else {
            vista.seleccionarFilas(rango.primera(), rango.ultima());
            vista.setResultado(rango.cantidad() + " coincidencia(s) para \"" + texto + "\" en "
                    + Predio.COLUMNAS[columna] + " (filas seleccionadas).");
        }
    }

    private void mostrarLista() {
        var predios = predioServicio.getPredios();
        var datos = new String[predios.size()][];
        for (int i = 0; i < datos.length; i++) {
            datos[i] = predios.get(i).toFila();
        }
        vista.mostrarDatos(datos);
    }
}
