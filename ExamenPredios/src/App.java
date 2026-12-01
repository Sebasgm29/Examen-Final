import controladores.PredioControlador;
import vistas.PredioVista;

public class App {
    public static void main(String[] args) {
        var vista = new PredioVista();
        new PredioControlador(vista);
        vista.setVisible(true);
    }
}
