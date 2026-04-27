package ec.edu.espoch.invernadero;

public class areaCultivo {

    private String nombreArea;
    private String cultivo;
    private String descripcionAmbiente;

    public areaCultivo(String nombreArea, String cultivo, String descripcionAmbiente) {
        this.nombreArea = nombreArea;
        this.cultivo = cultivo;
        this.descripcionAmbiente = descripcionAmbiente;
    }

    public String getNombreArea() {
        return nombreArea;
    }

    public String getCultivo() {
        return cultivo;
    }

    public String getDescripcionAmbiente() {
        return descripcionAmbiente;
    }

    public void mostrarArea() {
        System.out.println("Area: " + nombreArea);
        System.out.println("Cultivo: " + cultivo);
        System.out.println("Ambiente: " + descripcionAmbiente);
    }
}
