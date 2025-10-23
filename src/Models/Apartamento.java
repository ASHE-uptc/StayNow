package Models;

public class Apartamento extends Alojamiento {
    private int numHabitaciones;
    private boolean tieneParqueadero;

    public Apartamento(String codigo, String nombre, String ubicacion, double precioPorNoche,
                       int numHabitaciones, boolean tieneParqueadero) {
        super(codigo, nombre, ubicacion, precioPorNoche);
        this.numHabitaciones = numHabitaciones;
        this.tieneParqueadero = tieneParqueadero;
    }

    /**
     * Costo: precioPorNoche * dias, descuento por más de 2 habitaciones, recargo si tiene parqueadero.
     */
    @Override
    public double calcularCostoEstadia(int dias) {
        double base = precioPorNoche * dias;
        double descuento = (numHabitaciones >= 3) ? base * 0.05 : 0.0; // 5% si tiene 3+ habitaciones
        double recargoParqueadero = tieneParqueadero ? 3.0 * dias : 0.0; // ejemplo $3 por dia
        return base - descuento + recargoParqueadero;
    }

    @Override
    public String toCSV() {
        return String.join(",",
                "APARTAMENTO",
                codigo,
                nombre,
                ubicacion,
                String.valueOf(precioPorNoche),
                String.valueOf(numHabitaciones),
                String.valueOf(tieneParqueadero)
        );
    }
}
