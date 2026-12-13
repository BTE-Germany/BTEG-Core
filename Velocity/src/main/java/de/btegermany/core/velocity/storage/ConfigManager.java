package de.btegermany.core.velocity.storage;

import de.btegermany.core.common.storage.CommonConfigManager;

import java.nio.file.Path;

public class ConfigManager extends CommonConfigManager {
    private final Path dataPath;

    public ConfigManager(Path dataPath) {
        this.dataPath = dataPath;
    }

    public <T> T load(Class<T> configClass, String fileName) {
        return load(configClass, this.dataPath.resolve(fileName));
    }
}
