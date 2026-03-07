package automation.practice;

import org.testng.annotations.Test;
import utils.ConfigReader;

public class RegressionTests {

    @Test
    public void paymentTest() {

        String env = System.getProperty("env");

        String url = ConfigReader.getProperty(env.toLowerCase() + ".url");

        System.out.println("Regression Test - Payment executed on ENV: " + env);
        System.out.println("Application URL: " + url);

    }

}