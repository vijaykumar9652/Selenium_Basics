package Simple_programs;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Find_Element {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement username=driver.findElement(By.id("email"));
		username.sendKeys("vijay");
		WebElement password143=driver.findElement(By.id("pass"));
		password143.sendKeys("bantu@1234");
		String url=driver.getCurrentUrl();
		System.out.println(url);
		String title=driver.getTitle();
		System.out.println(title);
		WebElement login_btn_click=driver.findElement(By.name("login"));
		login_btn_click.click();
		if(title.contains("Facebook – log in or sign up")&&url.contains("https://www.facebook.com/")) {
			System.out.println("Test case passed");
		}
		else {
			System.out.println("failed");
		}
	}
}
