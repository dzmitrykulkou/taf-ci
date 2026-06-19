package com.tafs;

import static com.codeborne.selenide.Selenide.*;
import static com.tafs.config.ConfigProvider.config;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.WebDriverRunner;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

public abstract class BaseTest {

    @BeforeAll
    static void setup() {
        Configuration.browser = config().browser().value();
        Configuration.timeout = config().timeout();
        Configuration.baseUrl = config().baseUrl();
        Configuration.headless = config().headless();
        Configuration.browserSize = config().browserSize();
    }

    @BeforeEach
    void startBrowser() {
        open("");
    }

    @AfterEach
    void clearState() {
        if (WebDriverRunner.hasWebDriverStarted()) {
            clearBrowserCookies();
            clearBrowserLocalStorage();
        }
    }
}
