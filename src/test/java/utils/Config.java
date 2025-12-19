package utils;

import java.io.InputStream;
import java.util.Properties;

public class Config {

    private static final Properties props = new Properties();

    static {
        try (InputStream is = Config.class
                .getClassLoader()
                .getResourceAsStream("test.properties")) {

            props.load(is);

        } catch (Exception e) {
            throw new RuntimeException("Erro ao carregar test.properties", e);
        }
    }

    public static String get(String key) {
        return props.getProperty(key);
    }
}
