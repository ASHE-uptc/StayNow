package Exceptions;

/**
 * Lanzada cuando la fecha de salida es anterior a la de entrada.
 */
public class FechaInvalidaException extends Exception {
    public FechaInvalidaException(String mensaje) {
        super(mensaje);
    }
}