package Models;
import java.util.Objects;

public abstract class Alojamiento {
    protected String codigo;
    protected String nombre;
    protected String ubicacion;
    protected double precioPorNoche;

    public Alojamiento(String codigo, String nombre, String ubicacion, double precioPorNoche) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.precioPorNoche = precioPorNoche;
    }

    /**
     * Calcula el costo de estadía según el tipo de alojamiento y los días
     * 
     *
     * @param dias número de noches
     * @return costo total
     */
    public abstract double calcularCostoEstadia(int dias);

    public String mostrarInfo() {
        return String.format("%s (%s) - %s - $%.2f/noche", nombre, codigo, ubicacion, precioPorNoche);
    }

    /**
     * Convierte a CSV. Debe ser coherente con cargar desde CSV en el controlador.
     *
     * @return línea CSV representando el alojamiento
     */
    public abstract String toCSV();

    public String getCodigo() {
        return codigo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Alojamiento that = (Alojamiento) o;
        return Objects.equals(codigo, that.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }

}
