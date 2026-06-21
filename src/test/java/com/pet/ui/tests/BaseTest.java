package com.pet.ui.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

import static com.pet.config.Properties.PROP;

public abstract class BaseTest {
    @BeforeAll
    public static void beforeAll() {
        Configuration.baseUrl = PROP.getBaseUrl();
        Configuration.browser = PROP.getBrowserName();
        Configuration.browserSize = PROP.getBrowserSize();
        Configuration.pageLoadTimeout = PROP.getPageLoadTimeout();
        Configuration.timeout = PROP.getTimeout();
        Configuration.headless = PROP.isHeadless();
        Configuration.remote = PROP.getRemoteUrl();

        Configuration.screenshots = true;
    }

    @AfterEach
    public void tearDown() {
        Selenide.closeWebDriver();
    }
}
