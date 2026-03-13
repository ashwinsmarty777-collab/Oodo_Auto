//package sampleArt;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//import io.github.bonigarcia.wdm.WebDriverManager;
//
//public class Test { public static void main(String[] args) throws InterruptedException {
//
//	WebDriverManager.chromedriver().setup();
//	WebDriver driver = new ChromeDriver();
//	driver.get("https://practicetestautomation.com/practice-test-login/");
//	driver.manage().window().maximize();
//	Thread.sleep(2000);
//	WebElement user=driver.findElement(By.id("username"));
//	user.sendKeys("students");
//	user.clear();
//	Thread.sleep(2000);
//	user.sendKeys("student");
//	//driver.findElement(By.id("username")).sendKeys("student");
//	//Thread.sleep(2000);
//	driver.findElement(By.id("password")).sendKeys("Password123");
//	Thread.sleep(2000);
//	driver.findElement(By.id("submit")).click();
//	Thread.sleep(5000);
//	driver.findElement(By.xpath("//a[text()='Log out']")).click();
//    
//    
//	
//} 
//}