package com.org.Resumeproject;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import freemarker.core.ReturnInstruction.Return;

public class basetest {
	public WebDriver driver;
	public WebDriver  intializebrowser() throws Exception {
		Properties prop=new Properties();
		FileInputStream fis=new FileInputStream("C:\\Tharun\\Resumeproject\\global.properties");
		prop.load(fis);
		String browser=prop.getProperty("browsername");
		String url1=prop.getProperty("url");
		switch (browser.toLowerCase()) {
		case "chrome":
			

			driver=new ChromeDriver();
			driver.get(url1);
			driver.manage().window().maximize();
			break;
		case "firefox":
			driver=new FirefoxDriver();
			driver.get(url1);
			driver.manage().window().maximize();

			break;
		case "edge":
			driver=new EdgeDriver();
			driver.get(url1);
			driver.manage().window().maximize();

		default:
			System.out.println("entered browsername is not correct please check");
			break;
		}
		return driver;
		
	}
	
	public String screencapture(String filename,WebDriver driver) throws Exception {
		TakesScreenshot takesscreenshot=(TakesScreenshot)driver;
		File source=takesscreenshot.getScreenshotAs(OutputType.FILE);
		File dest=new File(System.getProperty("user.dir") + "//reports//" + filename + ".png");
		FileUtils.copyFile(source, dest);
		return System.getProperty("user.dir") + "//reports//" + filename + ".png";
	}

}
