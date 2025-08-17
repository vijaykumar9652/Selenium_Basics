package Simple_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class practice2 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/login/");
		driver.manage().window().maximize();
		WebElement username=driver.findElement(By.id("email"));
		WebElement password=driver.findElement(By.id("pass"));
		WebElement login=driver.findElement(By.id("loginbutton"));
		username.sendKeys("8008082019");
		password.sendKeys("Banothvijay");
		login.click();
		WebElement signup=driver.findElement(By.className("_97w5"));
		signup.click();
		WebElement firstname=driver.findElement(By.name("firstname"));
		firstname.sendKeys("vijaykumar");
		WebElement surname=driver.findElement(By.name("lastname"));
		surname.sendKeys("banoth");
		WebElement newpwd=driver.findElement(By.name("reg_passwd__"));
		newpwd.sendKeys("vijay");
		WebElement mobilenbr=driver.findElement(By.name("reg_email__"));
		mobilenbr.sendKeys("vijay@gmail.com");
		WebElement reenteremail=driver.findElement(By.name("reg_email_confirmation__"));
		surname.sendKeys("banoth");
		reenteremail.sendKeys("vijay@gmail.com");
		WebElement date=driver.findElement(By.name("birthday_day"));
		date.sendKeys("22");
		WebElement gender=driver.findElement(By.name("sex"));
		gender.sendKeys("u_0_5_NB");
		
	}
}
