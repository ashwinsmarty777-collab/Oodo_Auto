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
//	driver.get("https://letcode.in/test");
//	driver.manage().window().maximize();
//	Thread.sleep(2000);
//	driver.findElement(By.xpath("//a[@href='/edit']")).click();
//	Thread.sleep(5000);
//	driver.findElement(By.id("fullName")).sendKeys("Ashwin");
//	Thread.sleep(2000);
//	WebElement user=driver.findElement(By.id("join"));
//	user.clear();
//	Thread.sleep(2000);
//	
//	user.sendKeys("I Am Always Bad");
//	WebElement user1=driver.findElement(By.id("getMe"));
//	user1.clear();
//	Thread.sleep(2000);
//	user1.sendKeys("Lion");
//	
//	WebElement user2=driver.findElement(By.id("clearMe"));
//	user2.clear();
//	Thread.sleep(2000);
//	user2.sendKeys("JD");
//	
//	//WebElement user3=driver.findElement(By.id("clearMe"));
//	
//	
//	
////	driver.findElement(By.cssSelector("#username")).sendKeys("student");
////	Thread.sleep(2000);
////	driver.findElement(By.cssSelector("input[name='password'][type='password']")).sendKeys("Password123");
////	Thread.sleep(2000);
////	driver.findElement(By.cssSelector("button.btn")).click();
////	Thread.sleep(5000);
////    driver.findElement(By.xpath("//a[text()='Log out']")).click();
//
//    
//    
//    
//    
//    //	WebElement user=driver.findElement(By.id("username"));
////	user.sendKeys("students");
////	user.clear();
////	Thread.sleep(2000);
////	user.sendKeys("student");
////	//driver.findElement(By.id("username")).sendKeys("student");
////	//Thread.sleep(2000);
////	driver.findElement(By.id("password")).sendKeys("Password123");
////	Thread.sleep(2000);
////	driver.findElement(By.id("submit")).click();
////	Thread.sleep(5000);
////	driver.findElement(By.xpath("//a[text()='Log out']")).click();
////    
//    
//	
//} 
//}