package ec.edu.espoch.invernadero;

public class sistemaClimatico {

    public static void main(String[] args) {
        datosClimaDAO datosClimaDAO = new datosClimaDAO();

        datosClimaDAO.cargarDatosPredeterminados();

        System.out.println("==========================================");
        System.out.println(" SISTEMA DE SIMULACION DE INVERNADERO");
        System.out.println(" VALORES PREDETERMINADOS - AMBIENTE CALIDO");
        System.out.println("==========================================");
        System.out.println();

        datosClimaDAO.mostrarCalculos();

        System.out.println();
        System.out.println("Resumen de control:");
        System.out.println("- Temperatura mayor a 28 C: se activa ventilacion.");
        System.out.println("- Humedad del aire menor a 40%: se activa humidificador.");
        System.out.println("- Humedad del suelo menor a 30%: se activa bomba de riego.");
        System.out.println("- Luz menor a 30%: se activa luz artificial.");
    }
}
