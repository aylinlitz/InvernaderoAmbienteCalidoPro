package ec.edu.espoch.invernadero;

import java.util.ArrayList;

public class DatosClimaDAO {

    private ArrayList<CalculoAmbiental> listaCalculos;

    public DatosClimaDAO() {
        listaCalculos = new ArrayList<>();
    }

    public void agregarCalculo(CalculoAmbiental calculoAmbiental) {
        listaCalculos.add(calculoAmbiental);
    }

    public ArrayList<CalculoAmbiental> obtenerCalculos() {
        return listaCalculos;
    }

    public void cargarDatosPredeterminados() {
        AreaCultivo area = new AreaCultivo("Invernadero 1","Tomate", "Ambiente calido con alta temperatura, baja humedad y alta entrada de luz"
        );

        SensorClimatico temperatura = new SensorClimatico(TipoMedicion.TEMPERATURA,34.5,26.0,0.18,1.20);

        SensorClimatico humedadAire = new SensorClimatico(TipoMedicion.HUMEDAD_AIRE,35.0,55.0,0.10,0.50);

        SensorClimatico humedadSuelo = new SensorClimatico(TipoMedicion.HUMEDAD_SUELO,23.0,50.0,0.08,1.50);

        SensorClimatico luz = new SensorClimatico(TipoMedicion.LUZ,88.0,65.0,0.05,0.00);

        double tiempo = 1.0;

        agregarCalculo(new CalculoAmbiental(area, temperatura, tiempo));
        agregarCalculo(new CalculoAmbiental(area, humedadAire, tiempo));
        agregarCalculo(new CalculoAmbiental(area, humedadSuelo, tiempo));
        agregarCalculo(new CalculoAmbiental(area, luz, tiempo));
    }

    public void mostrarCalculos() {
        if (listaCalculos.isEmpty()) {
            System.out.println("No existen datos cargados.");
        } else {
            for (int i = 0; i < listaCalculos.size(); i++) {
                System.out.println("Medicion predeterminada numero " + (i + 1));
                listaCalculos.get(i).mostrarResultado();
            }
        }
    }
}
