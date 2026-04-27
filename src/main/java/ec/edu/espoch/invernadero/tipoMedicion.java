package ec.edu.espoch.invernadero;

public class tipoMedicion {

    private String nombre;
    private String unidad;

    public static final tipoMedicion TEMPERATURA = new tipoMedicion("Temperatura", "C");
    public static final tipoMedicion HUMEDAD_AIRE = new tipoMedicion("Humedad del aire", "%");
    public static final tipoMedicion HUMEDAD_SUELO = new tipoMedicion("Humedad del suelo", "%");
    public static final tipoMedicion LUZ = new tipoMedicion("Luz", "%");

    public tipoMedicion(String nombre, String unidad) {
        this.nombre = nombre;
        this.unidad = unidad;
    }

    public String getNombre() {
        return nombre;
    }

    public String getUnidad() {
        return unidad;
    }
}