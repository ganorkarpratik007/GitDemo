package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class guiElements {
	
	WebDriver driver;
	Actions action;

	private By txt_name = By.id("name");
	private By txt_mail = By.id("email");
	private By txt_phone = By.id("phone");
	private By txt_address = By.id("textarea");
	private By txt_gender = By.id("male");
	private By txt_Days1 = By.id("sunday");
	private By txt_Days2 = By.id("monday");
	private By txt_Days3 = By.id("tuesday");
	private By txt_Mov1 = By.id("saturday");
	private By txt_country = By.id("country");
	private By txt_colors = By.id("colors");
	
	public guiElements(WebDriver driver) {
		this.driver = driver;
		action = new Actions(driver);
	}
	public void enterName() {
		WebElement mov1 = driver.findElement(txt_Mov1);
		action.moveToElement(mov1);
		driver.findElement(txt_name).sendKeys("Rohit");
	}
	public void enterMail() {
		driver.findElement(txt_mail).sendKeys("abc@gmail");
	}
	public void enterPhone() {
		driver.findElement(txt_phone).sendKeys("9876543210");
	}
	public void enterAddress() {
		driver.findElement(txt_address).sendKeys("Ghatkopar,Mumbai-400415");
	}
	public void clickGender() {
		driver.findElement(txt_gender).click();
	}
	public void clickDays() {
		driver.findElement(txt_Days1).click();
		driver.findElement(txt_Days2).click();
		driver.findElement(txt_Days3).click();
		driver.findElement(txt_Days1).click();
	}
	public void selectConutry() {
		WebElement dropdown = driver.findElement(txt_country);
		Select select = new Select(dropdown);
		select.selectByVisibleText("India");		
	}
	public void selectColors() {
		WebElement multiSelect = driver.findElement(txt_colors);
		Select select = new Select(multiSelect);
		select.selectByVisibleText("Red");
		select.selectByIndex(1);
		select.selectByValue("green");
	}
	public void DummyTestAddedforGitTesting()
	{
		System.out.println("Android");
		System.out.println("iOS");
		System.out.println("Blackberry");
		System.out.println("Nokia");
		System.out.println("Lava");
	}
}
