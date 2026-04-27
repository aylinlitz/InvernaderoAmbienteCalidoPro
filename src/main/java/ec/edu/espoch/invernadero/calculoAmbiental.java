package ec.edu.espoch.invernadero;

public class calculoAmbiental {

    private areaCultivo areaCultivo;
    private sensorClimatico sensorClimatico;
    private double tiempo;
    private double valorCalculado;

    public calculoAmbiental(areaCultivo areaCultivo, sensorClimatico sensorClimatico, double tiempo) {
        this.areaCultivo = areaCultivo;
        this.sensorClimatico = sensorClimatico;
        this.tiempo = tiempo;
        this.valorCalculado = calcularValorFuturo();
    }

    public double calcularCambio() {
        return -sensorClimatico.getConstanteCambio()
                * (sensorClimatico.getValorActual() - sensorClimatico.getValorReferencia())
                + sensorClimatico.getEntradaSistema();
    }

    public double calcularValorFuturo() {
        return sensorClimatico.getValorActual() + tiempo * calcularCambio();
    }

    public tipoMedicion getTipoMedicion() {
        return sensorClimatico.getTipoMedicion();
    }

    public double getValorCalculado() {
        return valorCalculado;
    }

    public double getValorActual() {
        return sensorClimatico.getValorActual();
    }

    public String getUnidad() {
        return sensorClimatico.getTipoMedicion().getUnidad();
    }

    public String obtenerAccion() {
        tipoMedicion tipo = sensorClimatico.getTipoMedicion();

        if (tipo == tipoMedicion.TEMPERATURA && sensorClimatico.getValorActual() > 28) {
            return "Activar ventilador y abrir compuerta con el servo";
        }

        if (tipo == tipoMedicion.HUMEDAD_AIRE && sensorClimatico.getValorActual() < 40) {
            return "Activar humidificador";
        }

        if (tipo == tipoMedicion.HUMEDAD_SUELO && sensorClimatico.getValorActual() < 30) {
            return "Activar bomba de riego";
        }

        if (tipo == tipoMedicion.LUZ && sensorClimatico.getValorActual() < 30) {
            return "Encender luz artificial";
        }

        return "Mantener estado normal";
    }

    public void mostrarResultado() {
        System.out.println("------------------------------------------");
        areaCultivo.mostrarArea();
        System.out.println("------------------------------------------");
        sensorClimatico.mostrarSensor();
        System.out.println("Tiempo de simulacion: " + tiempo);
        System.out.println("Cambio estimado: " + calcularCambio() + " " + getUnidad());
        System.out.println("Valor calculado: " + valorCalculado + " " + getUnidad());
        System.out.println("Accion sugerida: " + obtenerAccion());
        System.out.println("------------------------------------------");
    }
}
