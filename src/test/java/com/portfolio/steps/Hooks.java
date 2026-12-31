package com.portfolio.steps;

import com.portfolio.driver.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
    @Before
    public void setUp(){
        DriverFactory.start();
    }
    @After
    public void tearDown(){
        DriverFactory.quit();
    }
}
