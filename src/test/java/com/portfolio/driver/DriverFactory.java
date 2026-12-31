package com.portfolio.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {
    private static final ThreadLocal<WebDriver> DRIVER= new ThreadLocal<>();
    private DriverFactory()
    {}
    public static void start(){
        //DRIVER.set(new ChromeDriver());
        var options = new org.openqa.selenium.chrome.ChromeOptions();
        if (Boolean.parseBoolean(com.portfolio.config.Config.get("headless"))) {
            options.addArguments("--headless=new", "--window-size=1366,768");
        }
        DRIVER.set(new ChromeDriver(options));
        DRIVER.get().manage().window().maximize();
    }

    public static WebDriver get(){
        return DRIVER.get();
    }

    public static void quit() {
        if (DRIVER.get()!=null){
            DRIVER.get().quit();
            DRIVER.remove();
        }
    }
}
