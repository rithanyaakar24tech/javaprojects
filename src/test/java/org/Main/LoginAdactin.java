package org.Main;

import java.io.IOException;
import java.util.Date;

import org.BaseClass.Base1;
import org.POJO.POJOLogin;
import org.POJO.POJORegister;
import org.jspecify.annotations.Nullable;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;
import org.openqa.selenium.WebElement;

public class LoginAdactin extends Base1 {

	@BeforeClass
	public static void openChrome() {
		launchBrowser();

	}
	@Ignore
	@Test
	public void testcase1() {
		// TODO Auto-generated method stub
		loadUrl("https://adactinhotelapp.com/index.php");
		
		String currentUrl = driver.getCurrentUrl();
		
		if(currentUrl.equals("https://adactinhotelapp.com/index.php")) {
			System.out.println("user naviagted to the adactin login home page");
		}
		else {
			System.out.println("user is not  naviagted to the adactin login home page");
		}
		POJOLogin p = new POJOLogin();
 
		type(p.getUsern(), "advay");
		type(p.getPassw(), "advay123456");
		click(p.getLoginbtn());
	}

	@Test
	public void testcase2() {
		// TODO Auto-generated method stub
		loadUrl("https://adactinhotelapp.com/index.php");
		Assert.assertTrue("homepageurl verification",driver.getCurrentUrl().equals("https://adactinhotelapp.com/index.php"));
		POJOLogin p = new POJOLogin();

		type(p.getUsern(), "Yahya123");
		
		String userAttribute = p.getUsern().getAttribute("value");
		Assert.assertEquals(userAttribute, "Yahya123");
		
		type(p.getPassw(), "Q5Y@kdJgfhU5LD");
		Assert.assertEquals(p.getPassw().getAttribute("value"), "Q5Y@kdJgfhU5LD");
		
		click(p.getLoginbtn());
		Assert.assertTrue("adactin search page verification",driver.getCurrentUrl().equals("https://adactinhotelapp.com/SearchHotel.php"));
		System.out.println("all steps in testcase 2 is executed succesfully");
	}
    
	@Test
	public void testcase3() {
		// TODO Auto-generated method stub
		loadUrl("https://adactinhotelapp.com/index.php");
		Assert.assertEquals("url verification",driver.getCurrentUrl(),"https://adactinhotelapp.com/index.php");

		POJOLogin p = new POJOLogin();

		type(p.getUsern(), "qwqwqwqwqwq");
		
		type(p.getPassw(), "advay123456");
		
		click(p.getLoginbtn());
		
		String invalidLoginMessage = p.getInvalidErrorText().getText();
		Assert.assertTrue(invalidLoginMessage.contains("Invalid Login "));
	}
    @Ignore
	@Test
	public void testcase4() {
		// TODO Auto-generated method stub
		loadUrl("https://adactinhotelapp.com/index.php");
		POJOLogin p = new POJOLogin();

		type(p.getUsern(), "");
		type(p.getPassw(), "");
		click(p.getLoginbtn());
		
		
	}

	@AfterClass
	public static void closeBroser() {
		//quitwindow();
	}
	
	@Before
	public void executionStarttime() {

		Date d=new Date();
		System.out.println(d);
	}
	
	@After
	public void executionEndtime() {
		Date d=new Date();
		System.out.println(d);
	}
	
	
	
	

}