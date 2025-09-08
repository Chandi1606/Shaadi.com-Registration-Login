package com.gqt.tests;

import java.io.FileInputStream;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadiLoginTest {

	public static void main(String[] args) throws Exception {
		
		//File input stream to convert to property file
		FileInputStream fis =new FileInputStream
		("E:\\GQT\\Automation Testing\\HybridDrivenFrameworkTest\\src\\com\\gqt\\utilities\\ShadiDataKey.properties");
		
		//to read properties present in property file
		Properties prop = new Properties();
		prop.load(fis);
		String memberLoginLinkKey = prop.getProperty("memberLoginLink");
		String unTfKey = prop.getProperty("unTf");
		String passTfKey = prop.getProperty("passTf");
		String submitBtnKey = prop.getProperty("submitBtn");
		String logoutLinkKey = prop.getProperty("logoutLink");
		String urlData = prop.getProperty("url");
		String unData = prop.getProperty("username");
		String passData = prop.getProperty("password");
		
		//testcase implementation
		ChromeDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		
		//to navigate to url
		driver.get(urlData);
		Thread.sleep(2000);
		
		//to welcome page
		driver.findElement(By.xpath(memberLoginLinkKey)).click();;
		Thread.sleep(2000);
		
		//to login page
		driver.findElement(By.xpath(unTfKey)).sendKeys(unData);
		driver.findElement(By.xpath(passTfKey)).sendKeys(passData);
		Thread.sleep(2000);
		driver.findElement(By.xpath(submitBtnKey)).click();
		Thread.sleep(2000);
		
		//home page
		driver.findElement(By.xpath(logoutLinkKey)).click();
		Thread.sleep(2000);
		
		driver.close();
		
	}

}
