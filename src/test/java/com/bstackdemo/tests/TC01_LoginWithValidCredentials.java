package com.bstackdemo.tests;

import org.testng.annotations.*;
import com.bstackdemo.pages.LoginPage;
import com.bstackdemo.utils.BaseTest;

public class TC01_LoginWithValidCredentials extends BaseTest {
	
  
  @Test()
  public void testLoginWithValidCredentials() {
	  
	  LoginPage lg = new LoginPage(driver);
	  
	  lg.login("demouser", "testingisfun99");
  }
}
