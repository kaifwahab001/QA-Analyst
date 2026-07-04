package com.kaifwahab.ecommerce.QA_Testing;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.Arrays;

public class Automation {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "D:\\QA Analyst\\chromedriver.exe");
//        searchFacebook();
        apply20username_password();

    }

    static void searchFacebook() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.facebook.com/register");
        System.out.println(driver.getTitle());
        driver.quit();
    }


    static void apply20username_password() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        ArrayList<String> usernames = new ArrayList<>(Arrays.asList("Kaif", "sharik", "wahab"));
        ArrayList<String> password = new ArrayList<>(Arrays.asList("Kaif", "sharik", "wahab"));
        driver.get("https://login.salesforce.com");

        // Iterate by index so we can apply the matching password for each username
        for (int i = 0; i < usernames.size(); i++) {
            String user = usernames.get(i);
            // guard in case password list is shorter
            String pass = i < password.size() ? password.get(i) : "";

            Thread.sleep(1000);
            // clear fields first, then enter values
            driver.findElement(By.id("username")).clear();
            driver.findElement(By.id("username")).sendKeys(user);
            driver.findElement(By.id("password")).clear();
            driver.findElement(By.id("password")).sendKeys(pass);
            // optionally pause to observe each entry
            Thread.sleep(500);
        }
        System.out.println("Data is printed");
        driver.quit();
    }

    static void salesForce() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://login.salesforce.com");

        driver.manage().window().fullscreen();
        Thread.sleep(1000);
        driver.findElement(By.id("username")).sendKeys("kaif");
        Thread.sleep(1000);
        driver.findElement(By.id("password")).sendKeys("12334");
        Thread.sleep(1000);
        driver.findElement(By.id("Login")).click();
        Thread.sleep(1000);

        System.out.println(driver.findElement(By.id("error")).getText());
        driver.quit();
    }
}
