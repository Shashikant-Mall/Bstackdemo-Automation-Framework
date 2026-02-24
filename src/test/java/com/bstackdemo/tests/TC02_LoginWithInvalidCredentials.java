package com.bstackdemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.bstackdemo.pages.LoginPage;
import com.bstackdemo.utils.BaseTest;

public class TC02_LoginWithInvalidCredentials extends BaseTest {


	@Test
	public void testLoginWithInvalidCredentials() {

		logger.info("Starting: TC02_LoginWithInvalidCredentials");
		LoginPage lp = new LoginPage(driver);
		logger.info("Open Login Page");
		lp.openLogin();
		logger.info("Enter invalid username");
		lp.selectUsername("inavlidUser");
		logger.info("Enter password");
		lp.selectPassword("testingisfun99");
		logger.info("Click on Login Button");
		lp.submitLogin();
		
		String errormsg = lp.getLoginErrorText();
		Assert.assertTrue(errormsg.contains("Invalid"));
		
		logger.info("Passed: TC02_LoginWithInvalidCredentials");

	}

}
