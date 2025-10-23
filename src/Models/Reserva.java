package Models;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Reserva: composición con Cliente y Alojamiento.
 */
public class Reserva {
    private String idReserva;
    private Cliente cliente;
    private Alojamiento alojamiento;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private double totalReserva;

    public Reserva(String idReserva, Cliente cliente, Alojamiento alojamiento,
                   LocalDate fechaEntrada, LocalDate fechaSalida) {
        this.idReserva = idReserva;
        this.cliente = cliente;
        this.alojamiento = alojamiento;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.totalReserva = 0.0;
    }

    /**
     * Calcula número de días (noches) entre entrada y salida.
     *
     * @return dias (long convertido a int)
     */
    public int calcularDias() {
        long dias = ChronoUnit.DAYS.between(fechaEntrada, fechaSalida);
        return (int) dias;
    }

    /**
     * Calcula el total usando el método polimórfico del alojamiento.
     */
    public void calcularTotal() {
        int dias = calcularDias();
        if (dias <= 0) {
            this.totalReserva = 0.0;
        } else {
            this.totalReserva = alojamiento.calcularCostoEstadia(dias);
        }
    }

    public String toCSV() {
        // idReserva,clienteId,alojamientoCodigo,fechaEntrada,fechaSalida,total
        return String.join(",",
                idReserva,
                cliente.getId(),
                alojamiento.getCodigo(),
                fechaEntrada.toString(),
                fechaSalida.toString(),
                String.format("%.2f", totalReserva)
        );
    }

    @Override
    public String toString() {
        return String.format("Reserva %s: Cliente %s - Alojamiento %s - %s a %s - Total: $%.2f",
                idReserva, cliente.getNombre(), alojamiento.getCodigo(),
                fechaEntrada, fechaSalida, totalReserva);
    }

    public String getIdReserva() {
        return idReserva;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Alojamiento getAlojamiento() {
        return alojamiento;
    }

    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public double getTotalReserva() {
        return totalReserva;
    }
}