package com.bstackdemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.bstackdemo.pages.CartPage;
import com.bstackdemo.pages.CheckoutPage;
import com.bstackdemo.pages.LoginPage;
import com.bstackdemo.pages.ProductPage;
import com.bstackdemo.utils.BaseTest;

public class TC07_PlaceOrderWithValidDetails extends BaseTest {

	@Test(priority=7)
	public void testPlaceOrder() {

		logger.info("Starting: TC07_PlaceOrderWithValidDetails");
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
		logger.info("Add product");
		product.addProduct("iPhone 12");

		CartPage cart = new CartPage(driver);
		logger.info("Open Cart Page");
		cart.openCart();
		logger.info("Click on Checkout");
		cart.clickOnCheckout();

		CheckoutPage check = new CheckoutPage(driver);
		logger.info("Fill customer details");
		check.enterFirstName("Jhon");
		check.enterLastName("Macron");
		check.fillAddress("Dwarka");
		check.fillState("Delhi");
		check.fillPostalCode("132458");
		logger.info("Click on PlaceOrder");
		check.placeOrder();

		Assert.assertEquals(check.getSuccessMessage(), "Your Order has been successfully placed.");
		
		logger.info("Passed: TC07_PlaceOrderWithValidDetails");
	}
}
