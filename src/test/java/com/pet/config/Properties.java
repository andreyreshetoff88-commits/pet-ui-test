package com.pet.config;

import org.aeonbits.owner.Config;
import org.aeonbits.owner.Config.LoadType;
import org.aeonbits.owner.Config.Sources;
import org.aeonbits.owner.Config.LoadPolicy;
import org.aeonbits.owner.ConfigFactory;

public class Properties {
    private static Class<? extends PropertiesInterface> getProperties() {
        String env = System.getProperty("env");

        if (env == null || env.equals("null") || env.equals("test")) {
            return PropertiesInterfaceTest.class;
        }

        throw new RuntimeException("Invalid value for system property 'env': " + env +
                ". Expected: null (not set), 'null', or 'test'");
    }

    public static final PropertiesInterface PROP = ConfigFactory.create(getProperties());

    @LoadPolicy(LoadType.MERGE)
    @Sources({"system:properties", "classpath:test.properties"})
    interface PropertiesInterfaceTest extends PropertiesInterface {
    }

    public interface PropertiesInterface extends Config {
        //Web settings
        @Key("webBrowserName")
        @DefaultValue("chrome")
        String getBrowserName();

        @Key("webBaseUrl")
        String getBaseUrl();

        @Key("webRemoteUrl")
        String getRemoteUrl();

        @Key("webBrowserSize")
        String getBrowserSize();

        @Key("webPageLoadTimeout")
        Long getPageLoadTimeout();

        @Key("webTimeout")
        Long getTimeout();

        @Key("webIsHeadless")
        Boolean isHeadless();

        //API settings
        @Key("noteListUrl")
        String getNoteListUrl();

        @Key("testApiToken")
        String getTestApiToken();

        @Key("testVerificationCode")
        String getTestVerificationCode();
    }
}
