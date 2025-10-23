package Models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 * Representa un pago asociado a una reserva (o independiente).
 */
public class Pago {
    private String idPago;
    private double monto;
    private String metodoPago;
    private LocalDateTime fechaPago;

    public Pago(double monto, String metodoPago) {
        this.idPago = UUID.randomUUID().toString();
        this.monto = monto;
        this.metodoPago = metodoPago;
        this.fechaPago = LocalDateTime.now();
    }

    public void registrarPago() {
        // Implementación simple; en un sistema real, aquí iría lógica adicional.
        this.fechaPago = LocalDateTime.now();
    }

    public String toCSV() {
        DateTimeFormatter fmt = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        return String.join(",",
                idPago,
                String.format("%.2f", monto),
                metodoPago,
                fechaPago.format(fmt)
        );
    }

    @Override
    public String toString() {
        return String.format("Pago %s - $%.2f - %s - %s", idPago, monto, metodoPago, fechaPago.toString());
    }
}