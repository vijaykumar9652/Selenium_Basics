package WebDriver_methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verification {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		String title=driver.getTitle();
		System.out.println(title);
		String url=driver.getCurrentUrl();
		System.out.println(url);
		if(title.contains("Facebook – log in or sign up") && url.contains("https://www.facebook.com/")) {
			System.out.println("testcase passed");
		}
		else {
			System.out.println("something went wrong");
		}

	}

}
