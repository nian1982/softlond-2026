package exceptions;

public class NombreProductoInvalidoException extends RuntimeException {

    public NombreProductoInvalidoException() {
        super("El nombre del producto es obligatorio");
    }
}
