package WebDriver_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Manage_methods {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://kseab.karnataka.gov.in/english");
		Thread.sleep(2000);
//		WebElement name=driver.findElement(By.xpath("//a[text()='Photo Gallery']"));
		WebElement name=driver.findElement(By.linkText("Photo Gallery"));
		name.click();
		Thread.sleep(2000);
		System.out.println("hi");
		driver.close();
	}
}
