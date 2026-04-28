package readers;

import java.util.List;

import models.Cliente;
import models.ClientePremium;
import models.ClienteRegular;

public class ClienteReader {

    private static final String FILE_NAME = "data/clientes.jsonl";

    public static List<Cliente> readAll() {
        return FileReader.read(FILE_NAME, ClienteReader::toCliente);
    }

    private static Cliente toCliente(String line) {
        String nombre = line.split("\"nombre\": \"")[1].split("\",")[0];
        String isPremiumStr = line.split("\"isPremium\": ")[1].replace("}", "");
        boolean isPremium = Boolean.parseBoolean(isPremiumStr);
        return isPremium
                ? new ClientePremium(nombre, true)
                : new ClienteRegular(nombre, false);
    }
}
