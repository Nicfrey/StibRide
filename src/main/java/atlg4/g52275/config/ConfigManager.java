package atlg4.g52275.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Give access to all properties from config.properties
 */
public class ConfigManager {

    /**
     * Create a new instance of ConfigManager with a new properties and the url of the resource of the project
     */
    private ConfigManager(){
        properties = new Properties();
        url = getClass().getClassLoader().getResource(FILE).getPath();
    }

    /**
     * The url of the properties file
     */
    private static final String FILE = "./config/config.properties";

    /**
     * The manager of properties file
     */
    private final Properties properties;

    /**
     * Link of the properties file
     */
    private final String url;

    /**
     * Load the properties from the url
     *
     * @throws IOException if the file is not found
     */
    public void load() throws IOException {
        try(InputStream inputStream = new FileInputStream(url)){
            properties.load(inputStream);
        } catch (IOException ex) {
            throw new IOException("Chargement configuration impossible",ex);
        }
    }

    /**
     * Return the value from the key name
     *
     * @param name key to be found
     * @return the value from the key-value pair
     */
    public String getProperties(String name){
        return properties.getProperty(name);
    }

    /**
     * Return the instance of the singleton
     * @return the instance of the singleton
     */
    public static ConfigManager getInstance(){
        return ConfigManagerHolder.INSTANCE;
    }

    private static class ConfigManagerHolder{
        private static final ConfigManager INSTANCE = new ConfigManager();
    }
}
