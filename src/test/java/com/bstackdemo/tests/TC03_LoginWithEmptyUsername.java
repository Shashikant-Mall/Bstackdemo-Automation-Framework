package com.bstackdemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.bstackdemo.pages.LoginPage;
import com.bstackdemo.utils.BaseTest;

public class TC03_LoginWithEmptyUsername extends BaseTest {
	
  @Test(priority=3)
  public void testLoginWithEmptyUsername() {
	  
	  logger.info("Starting: TC03_LoginWithEmptyUsername");
	  LoginPage lp = new LoginPage(driver);
	  logger.info("Open Login Page");
	  lp.openLogin();
	  logger.info("Enter password");
	  lp.selectPassword("testingisfun99");
	  logger.info("Click on Login Button");
	  lp.submitLogin();
	  
	  String errormsg = lp.getLoginErrorText();
	  Assert.assertTrue(errormsg.contains("Invalid"));
	  
	  logger.info("Passed: TC03_LoginWithEmptyUsername");
  }
}
