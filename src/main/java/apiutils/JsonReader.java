package apiutils;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;
import java.util.Map;

public class JsonReader {

    public static Map<String, Object> getData() {
        try {
            ObjectMapper mapper = new ObjectMapper();

            // ✅ Load from resources (correct way)
            InputStream input = JsonReader.class
                    .getClassLoader()
                    .getResourceAsStream("testdata.json");

            if (input == null) {
                throw new RuntimeException("❌ testdata.json NOT FOUND in resources folder");
            }

            return mapper.readValue(input, Map.class);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}