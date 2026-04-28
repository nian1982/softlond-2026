package readers;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class FileReader {

    public static <T> List<T> read(String fileName, Function<String, T> mapper) {
        List<T> result = new ArrayList<>();

        try {
            InputStream is = FileReader.class
                    .getClassLoader()
                    .getResourceAsStream(fileName);

            if (is == null) {
                throw new IllegalArgumentException("No se encontro el archivo: " + fileName);
            }

            BufferedReader reader = new BufferedReader(new InputStreamReader(is));

            String line;
            while ((line = reader.readLine()) != null) {
                result.add(mapper.apply(line));
            }

        } catch (Exception e) {
            throw new RuntimeException("Error leyendo archivo: " + fileName, e);
        }

        return result;
    }

    public static <K, T> Map<K, T> readAsMap(
            String fileName,
            Function<String, T> mapper,
            Function<T, K> keyMapper) {
        Map<K, T> result = new LinkedHashMap<>();

        for (T item : read(fileName, mapper)) {
            result.put(keyMapper.apply(item), item);
        }

        return result;
    }
}
