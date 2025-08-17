package Simple_programs;
import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
public class Launch_multiple_Browser_switch {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("1.Chrome\n2.Edge\n3.Firefox");
		System.out.println("enter a valid browser number:");
		int num=sc.nextInt();
		WebDriver driver;
		switch(num) {
		case 1:
			driver=new ChromeDriver();
			driver.get("https://www.facebook.com/");
			break;
		case 2:
			driver=new EdgeDriver();
			driver.get("https://www.facebook.com/");
			break;
		case 3: 
			driver=new FirefoxDriver();
			driver.get("https://www.facebook.com/");
			break;
		default:
			System.out.println("Enter a valid browser number");
		}
	}

}
