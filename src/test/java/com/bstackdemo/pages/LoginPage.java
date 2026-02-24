package com.bstackdemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import com.bstackdemo.utils.BasePage;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {

		super(driver);
	}

	// ====== Page Elements ======

	@FindBy(xpath = "//span[@id='signin']")
	WebElement signinBtn;

	@FindBy(xpath = "//div[contains(text(),'Select Username')]")
	WebElement usernameDropdown;

	@FindBy(xpath = "//div[contains(text(),'Select Password')]")
	WebElement passwordDropdown;

	@FindBy(xpath = "//button[@id='login-btn']")
	WebElement loginBtn;

	@FindBy(xpath = "//span[text()='Logout']")
	WebElement logoutBtn;

	@FindBy(xpath = "//h3[normalize-space()='Invalid Username']")
	WebElement loginErrorMsg;

	// ====== Page Actions ======

	public void openLogin() {
		wait.waitForClickable(signinBtn).click();
	}

	public void selectUsername(String username) {

		wait.waitForClickable(usernameDropdown).click();

		By userOption = By.xpath("//div[text()='" + username + "']");

		if (driver.findElements(userOption).size() > 0) {
			wait.waitForClickable(driver.findElement(userOption)).click();
		} else {
			wait.waitForVisibility(driver.findElement(By.xpath("//input[@id='react-select-2-input']")))
					.sendKeys(username);
			wait.waitForClickable(driver.findElement(By.xpath("//div[@id='react-select-2-option-1']"))).click();
		}
	}

	public void selectPassword(String password) {
		wait.waitForClickable(passwordDropdown).click();
		wait.waitForClickable(driver.findElement(By.xpath("//div[text()='" + password + "']"))).click();
	}

	public void submitLogin() {
		wait.waitForClickable(loginBtn).click();
	}

	public boolean isLogoutButtonVisible() {
		return wait.waitForVisibility(logoutBtn).isDisplayed();
	}

	public String getLoginErrorText() {
		return loginErrorMsg.getText();
	}

}
