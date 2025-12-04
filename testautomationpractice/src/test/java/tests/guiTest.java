package tests;

import java.time.Duration;
import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import pages.guiElements;
import pages.guiElements1;

public class guiTest {
	
	private WebDriver driver;
	
	@BeforeTest
	public void setup() {
		try (Scanner scanner = new Scanner(System.in)) {
			System.out.println("Enter your selection: \n1.chrome\n2.edge\n3.firefox");
			int i = scanner.nextInt();			
			
			if(i==1) {
								
				ChromeOptions options = new ChromeOptions();
				options.addArguments("--incognito");
				options.addArguments("--start-maximized"); //← use "--Kiosk" to start with full screen
				driver = new ChromeDriver(options); // ← assign to the field
				
				}
			else if(i==2) {
				 EdgeOptions options = new EdgeOptions();
			     options.addArguments("--inprivate");  
			     options.addArguments("--start-maximized"); //←use "--Kiosk" to start with full screen
				driver = new EdgeDriver(options); // ← assign to the field
			}
			else if(i==3) {
				
			    FirefoxOptions options = new FirefoxOptions();
			    options.addArguments("-private"); 
			    options.addArguments("--kiosk");
//            options.addArguments("--width=1280");
//            options.addArguments("--height=1024");
				driver = new FirefoxDriver(options); // ← assign to the field
			}
			else {
				System.out.println("Invalid input!");
			}
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        //driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/2018/09/automation-form.html");
}
	
	@Test(description = "Fill basic details and select lists")
	public void test() {
		
		guiElements ge = new guiElements(driver);
		ge.enterName();
		ge.enterMail();
		ge.enterPhone();
		ge.enterAddress();
	}
	@Test(description= "Fill other details includes gender, country etc")
	public void test1() {
		guiElements ge1 = new guiElements(driver);
		ge1.clickGender();
		ge1.clickDays();
		ge1.selectConutry();
		ge1.selectColors();
	}
	
	@Test(description = "Fill sortedList & other elements")
	public void test2() {
		guiElements1 ge2 = new guiElements1(driver);
		
		ge2.selectSortedList();
		ge2.datePicker1();
	}
	
	@AfterTest
	public void tearDown() {
		if(driver != null)
			driver.close();
	}
}
