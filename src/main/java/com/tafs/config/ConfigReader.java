package com.tafs.config;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({"system:properties", "system:env", "classpath:config.properties"})
public interface ConfigReader extends Config {
    BrowserType browser();

    long timeout();

    boolean headless();

    @Key("browser.size")
    String browserSize();

    @Key("base.url")
    String baseUrl();

    @Key("user.login")
    String userLogin();

    @Key("user.password")
    String userPassword();
}
