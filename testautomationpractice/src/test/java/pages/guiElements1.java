package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;


public class guiElements1 {

	WebDriver driver;
	Actions action;
	
	By txt_sortedList = By.id("animals");
	By txt_datePicker1 = By.id("datepicker");

	public guiElements1(WebDriver driver) {
		this.driver = driver;
		action = new Actions(driver);
	}
	
	public void selectSortedList() {
		WebElement SorterList = driver.findElement(txt_sortedList);
		Select select = new Select(SorterList);
		select.selectByVisibleText("Deer");	
	}
	public void datePicker1() {
		 driver.findElement(txt_datePicker1).click();
	}	
}
