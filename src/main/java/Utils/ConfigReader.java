package Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    public Properties getProperties() {

        Properties prop = new Properties();

        try {
            FileInputStream ip = new FileInputStream("./src/test/resources/Config/Config.properties");
            prop.load(ip);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return prop;
    }
}

