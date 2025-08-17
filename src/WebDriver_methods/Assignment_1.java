package WebDriver_methods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_1 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		
		Dimension size=driver.manage().window().getSize();
		System.out.println(size.height);
		System.out.println(size.width);
		
		Point corr=driver.manage().window().getPosition();
		System.out.println(corr.x);
		System.out.println(corr.y);
		
		String w_id = driver.getWindowHandle();
		System.out.println(w_id);
		driver.close();
	}

}
