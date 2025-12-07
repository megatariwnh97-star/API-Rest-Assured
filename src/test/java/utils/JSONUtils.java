package utils;

import java.nio.file.Files;
import java.nio.file.Paths;

public class JSONUtils {
    public static String getJson(String fileName) {
        try {
            return new String(
                    Files.readAllBytes(
                            Paths.get("src/test/resources/data/" + fileName)
                    )
            );
        } catch (Exception e) {
            throw new RuntimeException("Failed to read JSON file: " + fileName, e);
        }
    }
}
