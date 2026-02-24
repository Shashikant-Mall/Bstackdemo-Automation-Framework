package com.bstackdemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.bstackdemo.pages.CartPage;
import com.bstackdemo.pages.LoginPage;
import com.bstackdemo.pages.ProductPage;
import com.bstackdemo.utils.BaseTest;

public class TC06_RemoveItemFromCart extends BaseTest {
	@Test(priority=6)
	public void testRemoveItemFromCart() {

		logger.info("Starting: TC06_RemoveItemFromCart");
		LoginPage lp = new LoginPage(driver);

		logger.info("Open Login Page");
		lp.openLogin();
		logger.info("Enter username");
		lp.selectUsername("demouser");
		logger.info("Enter password");
		lp.selectPassword("testingisfun99");
		logger.info("Click on Login Button");
		lp.submitLogin();

		logger.info("Open Product Page");
		ProductPage product = new ProductPage(driver);
		
		logger.info("Add multiple products");
		product.addProduct("iPhone 12");
		product.addProduct("Galaxy S20");
		product.addProduct("Galaxy S20 Ultra");
		
		logger.info("Open Cart Page");
		CartPage cart = new CartPage(driver);
		cart.openCart();
		logger.info("Remove selected product");
		cart.removeProduct("iPhone 12");

		String count = cart.getCartCount();
		
		Assert.assertEquals(count, "2");
		
		logger.info("Passed: Starting: TC06_RemoveItemFromCart");
	}
}
