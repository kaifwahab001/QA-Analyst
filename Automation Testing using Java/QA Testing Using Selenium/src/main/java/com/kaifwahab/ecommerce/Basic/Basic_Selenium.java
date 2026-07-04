package com.kaifwahab.ecommerce.Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Basic_Selenium {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "D:\\QA Analyst\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        change_size(driver);

        driver.quit();
    }

    static void basic_selenium(WebDriver driver){
        // get page source
        driver.getPageSource();

        // website url
        driver.getCurrentUrl();

        // get page title
        driver.getTitle(); // give the title you search

        // window size change of any browser
        driver.manage().window().fullscreen();
        driver.manage().window().minimize();
        driver.manage().window().maximize();

        // navigate to specific link
        driver.navigate().to("https://facebook.com");


        // get text using <a> tag
        driver.findElement(By.linkText("hello")); // if bring this   <a>Hello</a>


        // locater
        By Locater = By.linkText("hello");
        By.name("username") ; // it is for input where name is present



        // Drop down menu : for this we need to install selenium support library or jar file for select
        Select dropSelect = new Select(driver.findElement(By.id("Grade")));
        dropSelect.selectByIndex(1);
        dropSelect.selectByValue("Kaif");
        dropSelect.selectByVisibleText("Kaif");


    }




    static void change_size(WebDriver driver) throws InterruptedException {
        driver.get("https://google.com");
        Thread.sleep(1000);
        driver.manage().window().minimize();
        Thread.sleep(1000);
        driver.manage().window().maximize();
        Thread.sleep(1000);
        driver.manage().window().fullscreen();
        Thread.sleep(1000);
        driver.manage().window().maximize();
        Thread.sleep(1000);
    }
}
