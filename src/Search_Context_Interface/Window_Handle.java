package Search_Context_Interface;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Window_Handle {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://kseab.karnataka.gov.in/english");
		
		String window_id=driver.getWindowHandle();
		System.out.println(window_id);
		driver.close();
	}

}
