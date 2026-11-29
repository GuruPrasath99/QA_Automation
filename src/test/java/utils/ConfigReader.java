package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class ConfigReader {

    private static ConfigReader instance;
    private final Map<ConfigFile, Properties> files = new HashMap<>();     // file → its loaded values
    String basePath = System.getProperty("user.dir") + "\\src\\test\\resources\\properties\\";


    private ConfigReader() throws IOException {                                               // private: no 'new' from outside
        System.out.println("Loading config files...");                     // should print ONCE
        for (ConfigFile file : ConfigFile.values()) {                      // load every file once
            files.put(file, load(basePath + file.getFileName()));
        }
    }

    public static ConfigReader getInstance() throws Exception {
        if (instance == null)
            instance = new ConfigReader();

        return instance;
    }

    public String getPropValue(ConfigFile file, String key) {
        String value = files.get(file).getProperty(key);
        if (value == null) {
            throw new RuntimeException("Key '" + key + "' not found in " + file.getFileName());
        }
        return value;
    }

    public Properties load(String path) throws IOException {
        File f = new File(path);
        Properties prop = new Properties();
        if (!f.exists()) {
            throw new FileNotFoundException("File is not present");
        }
        try (FileInputStream fis = new FileInputStream(f)) {
            prop.load(fis);
        }

        return prop;
    }

}
