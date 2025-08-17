package Simple_programs;

import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Practice1 {

	public static void main(String[] args) {
//		driver=new ChromeDriver();
//		driver.get("https://www.facebook.com/");
//		driver.manage().window().maximize();
		WebDriver driver=new FirefoxDriver();
		driver.get("https://www.facebook.com/");
//		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		
	}
}
