package com.tafs;

import static com.codeborne.selenide.Selenide.$;

import com.codeborne.selenide.Condition;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;

@Slf4j
public class SmokeTest extends BaseTest {
    @Test
    void smokeTest() {
        String expectedText = "Swag Labs";
        log.info("Smoke test started");
        $(".login_logo").shouldHave(Condition.text(expectedText));
    }
}
