package Simple_programs;
/*
public void get(String);-------------------
public void getTitle();--------------------
public String getCurrentUrl();-------------
public String getPageSource();-------------
public String getWindowHandle();
public String getWindowHandles();
public void close();---------------
public void quit();----------------
public Navigation navigate();{back, forward, refresh,to(String url), to(URL url)}--------
public Options manage();{maximize,minimize,full screen,get size,set size,get position,set position}------
public TargetLocator switchTo();
_______________________________________________________________________________________________
Use window().getPosition().getX() to get window position from left side as bellow.
driver.manage().window().getPosition().getX()
Use window().getPosition().getX() to get window position from right side as bellow.
driver.manage().window().getPosition().getY()
_________________________________________________________________________________________________
*/
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.MalformedInputException;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class All_methods {

	public static void main(String[] args)throws  MalformedURLException, InterruptedException {
		WebDriver driver=new ChromeDriver();
//		get(String url);
		driver.get("https://www.facebook.com/");
//		manage();
		driver.manage().window().maximize();
//		getTitle();
		String title=driver.getTitle();
		System.out.println("Title: "+title);
		Thread.sleep(2000);
//		getCurrenturl();
		String currenturl=driver.getCurrentUrl();
		System.out.println("webpage url: "+currenturl);
		Thread.sleep(2000);
//		getPageSource();
		String pagesource=driver.getPageSource();
		System.out.println("webpage source: "+pagesource);
		Thread.sleep(2000);
//		navigate()
//		back();
		driver.navigate().back();
		System.out.println("back navigation performed success");
		Thread.sleep(2000);
//		navigate().forward();
		driver.navigate().forward();
		System.out.println("forward navigation performed success");
		Thread.sleep(2000);
//		navigate().refresh();
		driver.navigate().refresh();
		System.out.println("refresh navigation performed success");
		Thread.sleep(2000);
//		to(String url);
		driver.navigate().to(currenturl);
		System.out.println("String url performed success");
		Thread.sleep(2000);
//		to(URL url);
		URL url=new URL("https://www.facebook.com/");
		driver.navigate().to(url);
		System.out.println("to(URL url) navigation performed success");
		Thread.sleep(2000);
//		manage();
//		maximize();
		driver.manage().window().maximize();
		Thread.sleep(2000);
//		full screen();
		driver.manage().window().fullscreen();
		Thread.sleep(2000);
//		getSize();
		Dimension get_size=driver.manage().window().getSize();
		System.out.println(get_size);
		Thread.sleep(2000);
//		setSize();
		driver.manage().window().setSize(new Dimension(1200,800));
		Thread.sleep(2000);
//		getPosition();
		Point get_position=driver.manage().window().getPosition();
		System.out.println(get_position);
		Thread.sleep(2000);
//		setPosition();
		driver.manage().window().setPosition(new Point(-8,-8));
		Thread.sleep(2000);
//		minimize();
		driver.manage().window().minimize();
	}

}
