package com.org.Resumeproject;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;


public class mainframedesign extends basetest {
	@Test
	public void project() throws Exception {
		
	WebDriver driver= intializebrowser();
	
	search ser=new search(driver);
	ser.fromto();
	ser.selectdate();
		ser.passengers();
		ser.search();
		System.out.println(ser.getconfirmationmesssage());
		assertEquals(ser.getconfirmationmesssage(), "Unfortunately, there are no flights available.");
	
	}
	

}
