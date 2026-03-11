package Hooks;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import Base.DriverFactory;


public class Hooks {

    @Before
    public void setup() {
        DriverFactory.initDriver();
        System.out.println("Browser Launched");
    }

    @After
    public void tearDown() {
        DriverFactory.getDriver().quit();
        System.out.println("Browser Closed");
    }
}