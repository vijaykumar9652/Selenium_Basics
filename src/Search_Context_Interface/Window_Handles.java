package Search_Context_Interface;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Window_Handles {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://kseab.karnataka.gov.in/english");
		Thread.sleep(2000);
		String window_id=driver.getWindowHandle();
		System.out.println(window_id);
		WebElement photo=driver.findElement(By.linkText("Photo Gallery"));
		photo.click();
		Set <String>windows_id=driver.getWindowHandles();
		for(String str:windows_id) {
			System.out.println(str);
		}
//		Set <String>windows_id=driver.getWindowHandles();
//		for(Object obj:windows_id) {
//			System.out.println(obj);
//		}
		
	}

}
