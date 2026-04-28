package readers;

import java.math.BigDecimal;
import java.util.List;

import models.Producto;

public class ProductoReader {

    private static final String FILE_NAME = "data/productos.jsonl";

    public static List<Producto> readAll() {
        return FileReader.read(FILE_NAME, ProductoReader::toProducto);
    }

    public static Producto toProducto(String line) {
        String nombre = line.split("\"nombre\": \"")[1].split("\",")[0];
        String precioStr = line.split("\"precio\": ")[1].replace("}", "");
        return new Producto(nombre, new BigDecimal(precioStr));
    }
}
