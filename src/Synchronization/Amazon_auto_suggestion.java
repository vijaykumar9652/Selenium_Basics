package Synchronization;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon_auto_suggestion {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		
		WebElement search=driver.findElement(By.id("twotabsearchtextbox"));
		search.sendKeys("watch");
		Thread.sleep(3000);
		
		List<WebElement> watch = driver.findElements(By.xpath("//div[text()='watch']"));
		for(WebElement e1:watch) {
			System.out.println(e1.getText());
		}
		driver.close();
	}

}
