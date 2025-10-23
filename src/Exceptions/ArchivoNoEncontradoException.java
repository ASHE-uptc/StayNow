package Exceptions;

/**
 * Lanzada al fallar la carga/guardado de archivos CSV (ejemplo).
 */
public class ArchivoNoEncontradoException extends Exception {
    public ArchivoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}