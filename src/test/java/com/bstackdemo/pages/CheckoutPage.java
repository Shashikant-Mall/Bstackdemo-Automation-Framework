package com.bstackdemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import com.bstackdemo.utils.BasePage;

public class CheckoutPage extends BasePage {

	public CheckoutPage(WebDriver driver) {
		super(driver);
	}

	// ====== Page Elements ======
	@FindBy(xpath = "//input[@id='firstNameInput']")
	WebElement firstName;

	@FindBy(xpath = "//input[@id='lastNameInput']")
	WebElement lastName;

	@FindBy(xpath = "//input[@id='addressLine1Input']")
	WebElement address;

	@FindBy(xpath = "//input[@id='provinceInput']")
	WebElement state;

	@FindBy(xpath = "//input[@id='postCodeInput']")
	WebElement postalCode;

	@FindBy(xpath = "//button[@id='checkout-shipping-continue']")
	WebElement submitBtn;

	@FindBy(xpath = "//legend[@id='confirmation-message']")
	WebElement successMsg;

	// ====== Page Actions ======

	public void enterFirstName(String name) {
		firstName.clear();
		firstName.sendKeys(name);
	}

	public void enterLastName(String lastName) {
		this.lastName.clear();
		this.lastName.sendKeys(lastName);
	}

	public void fillAddress(String Address) {
		address.clear();
		address.sendKeys(Address);
	}

	public void fillState(String State) {
		state.clear();
		state.sendKeys(State);
	}

	public void fillPostalCode(String PostalCode) {
		postalCode.clear();
		postalCode.sendKeys(PostalCode);
	}

	public void placeOrder() {
		submitBtn.click();
	}

	public String getSuccessMessage() {
		return successMsg.getText();
	}

}
