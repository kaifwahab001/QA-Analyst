package com.kaifwahab.project1.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HomePage {

    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "D:\\QA Analyst\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        // perform login activity on https://www.shadi.com    
        LoginPage loginPage = new LoginPage(driver, "https://shadi.com");
        loginPage.doLogin("kaif@gmail.com", "password");

        driver.quit();
    }
    
}