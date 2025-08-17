package Synchronization;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Google_auto_suggestions {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		
		WebElement search=driver.findElement(By.id("APjFqb"));
		search.sendKeys("java");
		Thread.sleep(3000);
		
		List<WebElement> auto = driver.findElements(By.xpath("//span[text()='java']"));
		for(WebElement e1:auto) {
			System.out.println(e1.getText());
		}
		driver.close();
	}
}
