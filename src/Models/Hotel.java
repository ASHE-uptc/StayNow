package Models;
import Models.*;

    /**
    * Hotel: tiene estrellas y opcional desayuno (recargo).
    */
public class Hotel extends Alojamiento {
    private int estrellas;
    private boolean servicioDesayuno;

    public Hotel(String codigo, String nombre, String ubicacion, double precioPorNoche,
                 int estrellas, boolean servicioDesayuno) {
        super(codigo, nombre, ubicacion, precioPorNoche);
        this.estrellas = estrellas;
        this.servicioDesayuno = servicioDesayuno;
    }

    /**
     * Costo: precioPorNoche * dias, más recargo por estrellas (por ejemplo 5% por cada estrella sobre 3)
     * y recargo fijo si incluye desayuno.
     */
    @Override
    public double calcularCostoEstadia(int dias) {
        double base = precioPorNoche * dias;
        double recargoEstrellas = 0;
        if (estrellas > 3) {
            recargoEstrellas = base * 0.03 * (estrellas - 3); // 3% por estrella sobre 3
        }
        double recargoDesayuno = servicioDesayuno ? 5.0 * dias : 0.0; // ejemplo $5 por dia
        return base + recargoEstrellas + recargoDesayuno;
    }

    @Override
    public String toCSV() {
        return String.join(",",
                "HOTEL",
                codigo,
                nombre,
                ubicacion,
                String.valueOf(precioPorNoche),
                String.valueOf(estrellas),
                String.valueOf(servicioDesayuno)
        );
    }
}

