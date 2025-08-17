package Simple_programs;
import java.util.Scanner;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Test_Browser {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a browser name:");
		String name=sc.next();
		WebDriver driver;
		if(name.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
			driver.get("https://www.facebook.com/");
			System.out.println("sucessfully completed");
		}
		else if(name.equalsIgnoreCase("Edge")) {
			driver=new EdgeDriver();
			driver.get("https://www.facebook.com/");
			System.out.println("sucessfully completed");
		}
		else if(name.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
			driver.get("https://www.facebook.com/");
			System.out.println("sucessfully completed");
		}
		else {
			System.out.println("invalid browser");
		}
		
	}

}
