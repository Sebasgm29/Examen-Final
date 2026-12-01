package vistas;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;
import modelos.Predio;

/** Ventana principal: solo muestra información y expone sus controles (no tiene lógica de negocio). */
public class PredioVista extends JFrame {

    private final JComboBox<String> cmbColumna = new JComboBox<>(Predio.COLUMNAS);
    private final JTextField txtBuscar = new JTextField(22);
    private final JButton btnBuscar = new JButton("Ordenar y buscar");
    private final JTextField txtTiempo = new JTextField(12);
    private final JLabel lblResultado = new JLabel(" ");
    private final JTable tblPredios = new JTable();

    public PredioVista() {
        super("Catastro de Antioquia - Búsqueda de predios");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);

        txtTiempo.setEditable(false);
        tblPredios.setAutoCreateRowSorter(false);

        var barra = new JPanel(new FlowLayout(FlowLayout.LEFT));
        barra.add(new JLabel("Buscar por:"));
        barra.add(cmbColumna);
        barra.add(new JLabel("Texto:"));
        barra.add(txtBuscar);
        barra.add(btnBuscar);
        barra.add(new JLabel("Tiempo:"));
        barra.add(txtTiempo);

        add(barra, BorderLayout.NORTH);
        add(new JScrollPane(tblPredios), BorderLayout.CENTER);
        add(lblResultado, BorderLayout.SOUTH);
    }

    // ----- entradas -----
    public int getColumna() {
        return cmbColumna.getSelectedIndex();
    }

    public String getTextoBusqueda() {
        return txtBuscar.getText();
    }

    // ----- eventos -----
    public void setBuscar(ActionListener evento) {
        btnBuscar.addActionListener(evento);
        txtBuscar.addActionListener(evento); // buscar también con Enter
    }

    // ----- salidas -----
    public void setTiempo(String tiempo) {
        txtTiempo.setText(tiempo);
    }

    public void setResultado(String mensaje) {
        lblResultado.setText(mensaje);
    }

    public void mostrarDatos(String[][] datos) {
        tblPredios.setModel(new DefaultTableModel(datos, Predio.COLUMNAS) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        });
    }

    /** Selecciona en la tabla las filas [primera, ultima] y las deja visibles. */
    public void seleccionarFilas(int primera, int ultima) {
        tblPredios.setRowSelectionInterval(primera, ultima);
        tblPredios.scrollRectToVisible(tblPredios.getCellRect(primera, 0, true));
    }

    public void limpiarSeleccion() {
        tblPredios.clearSelection();
    }
}
