package com.bstackdemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import com.bstackdemo.utils.BasePage;

public class CartPage extends BasePage {

	public CartPage(WebDriver driver) {
		super(driver);
	}

	// ====== Page Elements ======
	@FindBy(xpath = "//span[@class='bag bag--float-cart-closed']")
	WebElement cartBtn;

	@FindBy(xpath = "//span[@class='bag__quantity']")
	WebElement cartCount;

	@FindBy(xpath = "//div[@class='buy-btn']")
	WebElement checkoutBtn;

	@FindBy(xpath = "//div[@class='buy-btn'][text()='Continue Shopping']")
	WebElement continueShoppingBtn;

	// ====== Page Actions ======
	public void openCart() {
		wait.waitForClickable(cartBtn).click();
	}

	public String getCartCount() {
		return wait.waitForVisibility(cartCount).getText();
	}

	public void clickOnCheckout() {
		wait.waitForClickable(checkoutBtn).click();
	}

	public String getTextOfCheckoutBtn() {
		return checkoutBtn.getText();
	}

	public void clickOnContinueShopping() {
		wait.waitForClickable(continueShoppingBtn).click();
	}

	public void removeProduct(String productName) {

		WebElement removeBtn = 
		driver.findElement(By.xpath("//div[contains(@class,'shelf-item')][.//p[@class='title' and normalize-space()='"+productName+"']]//div[contains(@class,'shelf-item__del')]"));
		wait.waitForClickable(removeBtn).click();
	}

}
