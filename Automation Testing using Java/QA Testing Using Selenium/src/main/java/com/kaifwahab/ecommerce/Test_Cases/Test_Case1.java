package com.kaifwahab.ecommerce.Test_Cases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test_Case1 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "D:\\QA Analyst\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        // contain_string_in_pagesouce(driver);
        System.out.println(driver.getWindowHandle());

//        driver.quit();
    }


    static void contain_string_in_pagesouce(WebDriver driver) {
        // Aim is to check the text is present in teh source code or not
        driver.get("https://facebook.com");
        String page_source = driver.getPageSource();
        String str = "Explore the things";
        if (page_source.contains(str)) {
            System.out.println("True Contain");
        } else {
            System.out.println("False Not Contain");
        }
    }
}
