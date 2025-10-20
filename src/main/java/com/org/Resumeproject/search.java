package com.org.Resumeproject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.org.Resumeproject.abstractcomponent.abstractelements;

public class search extends abstractelements {
	WebDriver driver;
	public search(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	
	
	
	
	@FindBy(xpath="//div[contains(@class,'r-1awozwy')]/input[contains(@class,'r-10paoce')]")
	WebElement from;
	
	By fin=By.xpath("//div[contains(@class,'r-1awozwy')]/input[contains(@class,'r-10paoce')]");

	@FindBy(xpath="(//div[contains(@class,'r-1awozwy')]//input)[2]")
	WebElement to;
	
	@FindBy(xpath="//div[contains(@data-testid,'October')]//div[contains(@data-testid,'day-25')]")
	WebElement date;
	
	By dt=By.xpath("//div[contains(@data-testid,'October')]//div[contains(@data-testid,'day-25')]");
	
	@FindBy(xpath="(//div[@data-testid='home-page-travellers']/div)[2]")
	WebElement pass;
	@FindBy(xpath="//div[@data-testid='Adult-testID-plus-one-cta']")
	WebElement adult;
	
	@FindBy(xpath="//div[text()='Search Flight']/parent::div")
	WebElement sea;
	
	@FindBy(xpath="//div[contains(@class,'r-1777fci')]/div[contains(.,'flights available.')]")
	WebElement tex;
	
	By te=By.xpath("//div[contains(@class,'r-1777fci')]/div[contains(.,'flights available.')]");
	public void removepopup() {
		
	}
	
	public void fromto() throws Exception {
		visibilityelement(fin);
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()", from);
		from.click();
	from.sendKeys("del");
	to.click();
	to.sendKeys("vis");
	
	}
	
	public void selectdate() {
		visibilityelement(dt);
		date.click();
	}
	
	public void passengers() {
		pass.click();
		adult.click();
		pass.click();
	}
	public void search() {
		sea.click();
	}
	public String getconfirmationmesssage() {
		visibilityelement(te);
		String text=tex.getText();
		return text;
	}
}
