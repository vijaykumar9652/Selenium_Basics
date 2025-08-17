package Simple_programs;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Lauch_multiple_browsers {

	public static void main(String[] args) {
		WebDriver driver;
		driver=new ChromeDriver();
		driver=new EdgeDriver();
		driver=new FirefoxDriver();
	}

}
