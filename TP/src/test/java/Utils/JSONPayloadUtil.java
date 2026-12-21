package Utils;

import java.nio.file.Files;
import java.nio.file.Paths;

import org.json.JSONObject;

public class JSONPayloadUtil {

public static JSONObject readJson(String jsonFileName) {

    try {
        String jsonPath = "src/test/resources/payloads/" + jsonFileName;
        String jsonContent = new String(
                Files.readAllBytes(Paths.get(jsonPath))
        );

        return new JSONObject(jsonContent);

    } catch (Exception e) {
        throw new RuntimeException("Failed to read JSON file", e);
    }


  }
}
