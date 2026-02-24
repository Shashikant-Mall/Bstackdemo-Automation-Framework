package com.bstackdemo.tests;

import org.testng.Assert;
import org.testng.annotations.*;
import com.bstackdemo.pages.LoginPage;
import com.bstackdemo.utils.BaseTest;

public class TC01_LoginWithValidCredentials extends BaseTest {
	
  
  @Test(priority=1)
  public void testLoginWithValidCredentials() {
	  
	  logger.info("Starting: TC01_LoginWithValidCredentials");
	  LoginPage lp = new LoginPage(driver);
	  
	  logger.info("Open Login Page");
	  lp.openLogin();
	  logger.info("Entering username");
	  lp.selectUsername("demouser");
	  logger.info("Enter Password");
	  lp.selectPassword("testingisfun99");
	  logger.info("Click Login Button");
	  lp.submitLogin();
	  
	  boolean status = lp.isLogoutButtonVisible();
	  Assert.assertTrue(status);
	  logger.info("Passed: TC01_LoginWithValidCredentials");
  }
}
