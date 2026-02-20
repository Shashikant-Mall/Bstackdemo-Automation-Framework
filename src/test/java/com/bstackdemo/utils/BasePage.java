package com.bstackdemo.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class BasePage {

	protected WebDriver driver;
	protected WaitUtils wait;
	
	//constructor
	public  BasePage(WebDriver driver) {              
		this.driver=driver;
		PageFactory.initElements(driver, this);
		wait = new WaitUtils(driver, 10);
	}
}
