package exceptions;

public class NombreClienteInvalidoException extends RuntimeException {

    public NombreClienteInvalidoException() {
        super("El nombre del cliente es obligatorio");
    }
}
