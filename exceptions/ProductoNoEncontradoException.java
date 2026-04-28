package exceptions;

public class ProductoNoEncontradoException extends RuntimeException {

    public ProductoNoEncontradoException(String nombre) {
        super("No existe un producto con el nombre: " + nombre);
    }
}
