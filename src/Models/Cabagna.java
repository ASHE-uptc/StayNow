package Models;

/**
 * Cabaña (sin ñ): zona (montaña/playa/urbana) y capacidad de personas.
 */
public class Cabagna extends Alojamiento {
    private String zona;
    private int capacidadPersonas;

    public Cabagna(String codigo, String nombre, String ubicacion, double precioPorNoche,
                  String zona, int capacidadPersonas) {
        super(codigo, nombre, ubicacion, precioPorNoche);
        this.zona = zona;
        this.capacidadPersonas = capacidadPersonas;
    }

    /**
     * Costo: precioPorNoche * dias. Si zona es "montaña" o "playa" aplica recargo estacional.
     * Si la capacidad es alta, se aplica un pequeño descuento por persona adicional.
     */
    @Override
    public double calcularCostoEstadia(int dias) {
        double base = precioPorNoche * dias;
        double recargoZona = 0.0;
        if ("playa".equalsIgnoreCase(zona) || "montaña".equalsIgnoreCase(zona)) {
            recargoZona = base * 0.10; // 10% recargo
        }
        double descuentoCapacidad = (capacidadPersonas > 4) ? base * 0.05 : 0.0; // 5% descuento si capacidad >4
        return base + recargoZona - descuentoCapacidad;
    }

    @Override
    public String toCSV() {
        return String.join(",",
                "CABAÑA",
                codigo,
                nombre,
                ubicacion,
                String.valueOf(precioPorNoche),
                zona,
                String.valueOf(capacidadPersonas)
        );
    }
}