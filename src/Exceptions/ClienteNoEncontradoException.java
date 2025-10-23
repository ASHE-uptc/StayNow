package Exceptions;

/**
 * Lanzada cuando no se encuentra un cliente por su ID.
 */
public class ClienteNoEncontradoException extends Exception {
    public ClienteNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}