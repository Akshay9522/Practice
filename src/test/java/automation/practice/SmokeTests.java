package automation.practice;

import org.testng.annotations.Test;
import utils.ConfigReader;

public class SmokeTests {

    @Test
    public void loginTest() {

        String env = System.getProperty("env");

        String url = ConfigReader.getProperty(env.toLowerCase() + ".url");

        System.out.println("Smoke Test - Login executed on ENV: " + env);
        System.out.println("Application URL: " + url);

    }

}