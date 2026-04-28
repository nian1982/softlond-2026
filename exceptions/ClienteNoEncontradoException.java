package exceptions;

public class ClienteNoEncontradoException extends RuntimeException {

    public ClienteNoEncontradoException(String nombre) {
        super("No existe un cliente con el nombre: " + nombre);
    }
}
