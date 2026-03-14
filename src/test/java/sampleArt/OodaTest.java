package sampleArt;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class OodaTest {

@Test
public void runAutomation() throws InterruptedException {

    WebDriverManager.chromedriver().setup();
    WebDriver driver = new ChromeDriver();

    driver.manage().window().maximize();
    driver.get("http://192.168.10.128:8069/web/login");

    Thread.sleep(2000);

    // Enter Email
    driver.findElement(By.id("login")).sendKeys("ashwine@iinvsys.org");

    // Enter Password
    driver.findElement(By.id("password")).sendKeys("Welcome@123");

    // Click Login
    driver.findElement(By.xpath("//button[contains(text(),'Log in')]")).click();

    Thread.sleep(4000);

    // Close error popup
    List<WebElement> popup = driver.findElements(By.xpath("//button[@class='o_notification_close btn']"));
    if (popup.size() > 0) {
        popup.get(0).click();
    }

    Thread.sleep(3000);

    // Click attendance dropdown
    WebElement greenBtn = driver.findElement(
            By.xpath("(//button[contains(@class,'dropdown-toggle')])[3]"));
    greenBtn.click();

    Thread.sleep(2000);

    // Check if checkout exists
    List<WebElement> checkout = driver.findElements(
            By.xpath("//button[contains(@class,'btn-warning')]"));

    if (checkout.size() > 0) {

        checkout.get(0).click();
        System.out.println("User was Checked-In → Now Checked-Out");

    } else {

        WebElement checkin = driver.findElement(
                By.xpath("//button[contains(@class,'btn-success')]"));

        checkin.click();
        System.out.println("User was Checked-Out → Now Checked-In");
    }

    Thread.sleep(3000);
    driver.quit();
}
}