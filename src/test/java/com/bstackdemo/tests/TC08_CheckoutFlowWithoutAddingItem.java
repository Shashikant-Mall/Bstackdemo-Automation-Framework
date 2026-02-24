package com.bstackdemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.bstackdemo.pages.CartPage;
import com.bstackdemo.pages.LoginPage;
import com.bstackdemo.pages.ProductPage;
import com.bstackdemo.utils.BaseTest;

public class TC08_CheckoutFlowWithoutAddingItem extends BaseTest {

	@Test(priority=8)
	public void testCheckoutFlowWithoutAddingItem() {
      
		logger.info("Staring: TC08_CheckoutFlowWithoutAddingItem");
		LoginPage lp = new LoginPage(driver);

		logger.info("Open Login Page");
		lp.openLogin();
		logger.info("Enter username");
		lp.selectUsername("demouser");
		logger.info("Enter password");
		lp.selectPassword("testingisfun99");
		logger.info("Click on Login Button");
		lp.submitLogin();

		// ProductPage product = new ProductPage(driver);
		// product.addProduct("iPhone 12");

		CartPage cart = new CartPage(driver);
		logger.info("Open Cart Page");
		cart.openCart();
		int count = Integer.parseInt(cart.getCartCount());
		String text = cart.getTextOfCheckoutBtn();

		logger.info("Validating cart count is zero");
		Assert.assertEquals(count, 0, "Cart should be empty");

		if (text.equalsIgnoreCase("Checkout")) {
			Assert.fail();
		} else {
			Assert.assertTrue(true);
			cart.clickOnContinueShopping();
		}
		
		logger.info("Passed: TC08_CheckoutFlowWithoutAddingItem");

	}

}
