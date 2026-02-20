package com.bstackdemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import com.bstackdemo.utils.BasePage;

public class LoginPage extends BasePage{
	
	
	public LoginPage(WebDriver driver) {
		
		super(driver);
	}
	
	// ====== Page Elements ======
	
	@FindBy(xpath="//span[@id='signin']")
	WebElement signinBtn;
	
	@FindBy(xpath="//div[contains(text(),'Select Username')]")
	WebElement selectUsername;
	
	@FindBy(xpath="//div[contains(text(),'Select Password')]")
	WebElement selectPassword;
	
	@FindBy(xpath="//button[@id='login-btn']")
	WebElement loginBtn;
	
	
	// ====== Page Actions ======
	
	public void login(String username, String password) {
		wait.waitForVisibility(signinBtn).click();
		
		// Open username dropdown
	    wait.waitForClickable(selectUsername).click();
	    driver.findElement(By.xpath("//div[text()='" + username + "']")).click();
		
	 // Open password dropdown
	    wait.waitForClickable(selectPassword).click();
	    driver.findElement(By.xpath("//div[text()='" + password + "']")).click();
		
		wait.waitForClickable(loginBtn).click();
		
	}

}
