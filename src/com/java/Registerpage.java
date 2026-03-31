package com.java;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Registerpage {
	
	WebDriver driver;
	
	public Registerpage(WebDriver driver) {
		this.driver = driver;
	}
	
     public void setFname(String fname) {
    	 WebElement Fname = driver.findElement(By.xpath("//input[@name='firstName']"));
    	 Fname.sendKeys(fname);
     }
    	 
    public void setLname(String lname) {
    	WebElement Lname = driver.findElement(By.xpath("//input[@name='lastName']"));
    	Lname.sendKeys(lname);
    }
    
    public void setPhone(String phone) {
    	WebElement Phone = driver.findElement(By.xpath("//input[@name='phone']"));
    	Phone.sendKeys(phone);
    }
    	
    public void setEmail(String email) {
    	WebElement Email = driver.findElement(By.id("userName"));
    	Email.sendKeys(email);
    }
    public void setAddress(String address) {
    	WebElement Address = driver.findElement(By.name("address1"));
    	Address.sendKeys(address);
    }
    	
    public void setCity(String city) {
    	WebElement City = driver.findElement(By.cssSelector("input[name='city']"));
    	City.sendKeys(city);
    }
    	
    public void setState(String state) {
    	WebElement State = driver.findElement(By.name("state"));
    	State.sendKeys(state);
    }
    
    public void setPost(String post) {
    	WebElement Post = driver.findElement(By.name("postalCode"));
    	Post.sendKeys(post);
    }
    
    public void setCountry(String country) {
    	WebElement count = driver.findElement(By.xpath("//select[@name='country']"));
    	Select select=new Select(count);
    	select.selectByVisibleText(country);
    	
    }
    
    public void setUser(String user) {
    	WebElement User = driver.findElement(By.name("email"));
    	User.sendKeys(user);
    }
    
    public void setPass(String pass) {
    	WebElement Pass = driver.findElement(By.name("password"));
    	Pass.sendKeys(pass);
    }
    public void setConf(String conf) {
    	WebElement Conf = driver.findElement(By.name("confirmPassword"));
    	Conf.sendKeys(conf);
    }
    public void setSubmit() {
    	WebElement Submit = driver.findElement(By.name("submit"));
    	Submit.click();
    }
    
    
    }
    
 
      
        
        
    
    

	

	


