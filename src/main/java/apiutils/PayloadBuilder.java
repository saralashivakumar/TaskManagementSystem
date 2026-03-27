package apiutils;

import java.util.HashMap;
import java.util.Map;

public class PayloadBuilder {

    public static Map<String, Object> createUser(String name, String job) {

        Map<String, Object> payload = new HashMap<>();
        payload.put("name", name);
        payload.put("job", job);

        return payload;
    }
}