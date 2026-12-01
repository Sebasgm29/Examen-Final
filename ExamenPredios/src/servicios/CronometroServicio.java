package servicios;

/** Mide el tiempo transcurrido de un proceso. */
public class CronometroServicio {

    private long inicio;

    public void iniciar() {
        inicio = System.nanoTime();
    }

    public double getMilisegundos() {
        return (System.nanoTime() - inicio) / 1_000_000.0;
    }

    public String getTexto() {
        return String.format("%.3f ms", getMilisegundos());
    }
}
