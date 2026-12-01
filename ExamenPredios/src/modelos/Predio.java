package modelos;

/** Predio catastral: una fila del archivo plano. */
public class Predio {

    public static final String[] COLUMNAS = {"NPN", "Municipio", "Dirección", "Ficha"};

    private final String npn;
    private final String municipio;
    private final String direccion;
    private final String ficha;

    public Predio(String npn, String municipio, String direccion, String ficha) {
        this.npn = npn;
        this.municipio = municipio;
        this.direccion = direccion;
        this.ficha = ficha;
    }

    public String getNpn() {
        return npn;
    }

    public String getMunicipio() {
        return municipio;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getFicha() {
        return ficha;
    }

    /** Devuelve el valor de una columna (0=NPN, 1=Municipio, 2=Dirección, 3=Ficha). */
    public String getValor(int columna) {
        return switch (columna) {
            case 0 -> npn;
            case 1 -> municipio;
            case 2 -> direccion;
            case 3 -> ficha;
            default -> throw new IllegalArgumentException("Columna inválida: " + columna);
        };
    }

    public String[] toFila() {
        return new String[]{npn, municipio, direccion, ficha};
    }
}
