package com.test;

//import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.java.Registerpage;

public class Baseclass {
	
	WebDriver driver;
	Registerpage obj;
	
	@BeforeClass
	public void testconfig() {
		WebDriver driver = new ChromeDriver();
		
		obj = new Registerpage(driver);
		
		driver.get("https://demo.guru99.com/test/newtours/register.php");
		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}

	@AfterClass
	public void TearDown() {
		System.out.println("All Test cases are Executed");
	

	}}


