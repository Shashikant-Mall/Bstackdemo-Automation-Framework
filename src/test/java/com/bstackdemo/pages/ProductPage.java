package com.bstackdemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import com.bstackdemo.utils.BasePage;

public class ProductPage extends BasePage {

	public ProductPage(WebDriver driver) {
		super(driver);
	}

	// ====== Page Elements ======
	@FindBy(xpath="//div[@class='float-cart__close-btn']")
	WebElement closeCartBtn;

	// ====== Page Actions ======
	public void addProduct(String productName) {
		WebElement products=driver.findElement(
				By.xpath("//p[@class='shelf-item__title'][normalize-space()='"+productName+"']/following-sibling::div[text()='Add to cart']"));
		wait.waitForVisibility(products).click();
		wait.waitForClickable(closeCartBtn).click();
	}

	


}
