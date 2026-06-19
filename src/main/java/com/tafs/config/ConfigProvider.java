package com.tafs.config;

import org.aeonbits.owner.ConfigCache;

public final class ConfigProvider {
    private ConfigProvider() {}

    public static ConfigReader config() {
        return ConfigCache.getOrCreate(ConfigReader.class);
    }
}
