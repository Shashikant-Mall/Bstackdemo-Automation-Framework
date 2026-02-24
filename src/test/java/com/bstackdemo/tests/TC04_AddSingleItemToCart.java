package com.bstackdemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.bstackdemo.pages.CartPage;
import com.bstackdemo.pages.LoginPage;
import com.bstackdemo.pages.ProductPage;
import com.bstackdemo.utils.BaseTest;

public class TC04_AddSingleItemToCart extends BaseTest {
	
  @Test(priority=4)
  public void testAddSingleItemtoCart() {
	  
	  logger.info("Starting: TC04_AddSingleItemToCart");
	  LoginPage lp = new LoginPage(driver);
	  logger.info("Open Login Page");
	  lp.openLogin();
	  logger.info("Enter username");
	  lp.selectUsername("demouser");
	  logger.info("Enter Password");
	  lp.selectPassword("testingisfun99");
	  logger.info("Click on Login button");
	  lp.submitLogin();
	  
	  logger.info("Add product");
	  ProductPage product = new ProductPage(driver);
	  product.addProduct("iPhone 12");

	  CartPage cart =new CartPage(driver);
	  Assert.assertEquals(cart.getCartCount(), "1");
	  logger.info("Passed: TC04_AddSingleItemToCart");
  }
}
