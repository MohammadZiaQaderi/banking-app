
import java.io.*;
import java.util.*;

public class EnvLoader {
    public static Map<String, String> loadEnv(String filePath) throws IOException {
        Map<String, String> env = new HashMap<>();
        BufferedReader reader = new BufferedReader(new FileReader(filePath));
        String line;
        while ((line = reader.readLine()) != null) {
            if (line.trim().isEmpty() || line.startsWith("#")) continue;
            String[] parts = line.split("=", 2);
            if (parts.length == 2) {
                env.put(parts[0].trim(), parts[1].trim());
            }
        }
        reader.close();
        return env;
    }
}
