package com.kaifwahab.project1.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    private By keyEmail =  By.name("user_login_email");
    private By keyPassword =  By.name("user_login_pass");
    private By btnLogin =  By.linkText("Login");
    private By btnSubmit = By.xpath("//button[@name='submit' and @type='submit' and text()='Sign in']");
    private By btnGoogleClose = By.xpath("//button[@class='close']");

    LoginPage(WebDriver driver, String url ){
        this.driver = driver;
        driver.get(url);
    }

    public  void doLogin( String email, String password) throws InterruptedException{
        driver.manage().window().maximize();
        driver.findElement(btnLogin).click();
        Thread.sleep(1000);
        driver.findElement(keyEmail).sendKeys(email);
        driver.findElement(btnGoogleClose).click();;
        driver.findElement(keyPassword).sendKeys(password);
        driver.findElement(btnSubmit).click();
        Thread.sleep(2000);
    }
}

