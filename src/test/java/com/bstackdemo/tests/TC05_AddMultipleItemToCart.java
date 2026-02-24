package com.bstackdemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.bstackdemo.pages.CartPage;
import com.bstackdemo.pages.LoginPage;
import com.bstackdemo.pages.ProductPage;
import com.bstackdemo.utils.BaseTest;

public class TC05_AddMultipleItemToCart extends BaseTest {
	@Test(priority=5)
	public void testAddMultipleItemToCart() {

		logger.info("Starting: TC05_AddMultipleItemToCart");
		LoginPage lp = new LoginPage(driver);
		logger.info("Open Login Page");
		lp.openLogin();
		logger.info("Enter username ");
		lp.selectUsername("demouser");
		logger.info("Enter password");
		lp.selectPassword("testingisfun99");
		logger.info("Click on Login Button");
		lp.submitLogin();

		logger.info("Open Product Page");
		ProductPage product = new ProductPage(driver);
		logger.info("Add Multiple products");
		product.addProduct("iPhone 12");
		product.addProduct("Galaxy S20");
		product.addProduct("Galaxy S20 Ultra");

		CartPage cart = new CartPage(driver);
		logger.info("Open Cart Page");
		cart.openCart();
		String count = cart.getCartCount();
		logger.info("Count products");
		Assert.assertEquals(count, "3");
		
		logger.info("Passed: TC05_AddMultipleItemToCart");
	}
}
