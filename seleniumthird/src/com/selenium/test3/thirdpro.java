package com.selenium.test3;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class thirdpro{

    public static void main(String[] args) throws InterruptedException {

        // Setup ChromeDriver
    	System.setProperty("webdriver.chrome.driver","C:\\Users\\rudra\\Desktop\\devops3\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        // Open the HTML file
        driver.get("C:\\Users\\rudra\\Desktop\\devops3\\index.html");

        driver.manage().window().maximize();

        // Enter Name
        driver.findElement(By.id("name")).sendKeys("Rahul Sharma");

        // Enter Email
        driver.findElement(By.id("email")).sendKeys("rahul@gmail.com");

        // Enter Password
        driver.findElement(By.id("password")).sendKeys("123456");

        // Confirm Password
        driver.findElement(By.id("confirmPassword")).sendKeys("123456");

        // Select Gender (Male)
        driver.findElement(By.xpath("//input[@value='male']")).click();

        // Select Course
        WebElement courseDropdown = driver.findElement(By.id("course"));
        Select course = new Select(courseDropdown);
        course.selectByVisibleText("B.Tech");

        // Wait for 2 seconds
        Thread.sleep(2000);

        // Click Register
        driver.findElement(By.className("submit-btn")).click();

        // Wait to see result
        Thread.sleep(3000);

        // Close browser
        driver.quit();
    }
}