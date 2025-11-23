package creational.singleton;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConfigurationManager {

    Map<String, String> configs;

    public static volatile ConfigurationManager configurationManager;

    private ConfigurationManager() {
        // Read the configs from the file and store them while creation of the object
        configs = new ConcurrentHashMap<>();
    }

    public static ConfigurationManager getInstance() {
        if (configurationManager == null) {
            synchronized (ConfigurationManager.class) {
                if (configurationManager == null)
                    configurationManager = new ConfigurationManager();
            }
        }
        System.out.println(configurationManager.hashCode());
        return configurationManager;
    }
}
