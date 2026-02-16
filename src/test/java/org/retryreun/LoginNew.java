
package org.retryreun;

import java.util.Date;

import org.BaseClass.Base1;
import org.POJO.POJOLogin;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class LoginNew extends Base1 {

	@BeforeClass
	public  void openChrome() {

	}

	@Test(groups = {"SmokeTesting","RegressionTesting"})
	public void testcase1() {
		// TODO Auto-generated method stub
		System.out.println("First test case started");
		loadUrl("https://adactinhotelapp.com/index.php");

		Assert.assertTrue(driver.getCurrentUrl().equals("https://adactinhotelapp.com/index.php"));
		
		POJOLogin p = new POJOLogin();

		type(p.getUsern(), "advay");//username box is not yt developed
		Assert.assertTrue(p.getUsern().getAttribute("value").equals("advay"));
		type(p.getPassw(), "advay123456");
		click(p.getLoginbtn());
	}

	@Test(groups = {"SmokeTesting","RegressionTesting"},dependsOnGroups = "SmokeTesting")
	public void testcase2() {
		// TODO Auto-generated method stub
		loadUrl("https://adactinhotelapp.com/index.php");
		POJOLogin p = new POJOLogin();

		type(p.getUsern(), "Yahya123");
		type(p.getPassw(), "Q5Y@kdJgfhU5LD");
		click(p.getLoginbtn());
	}
	@Test(retryAnalyzer = FailedRerun.class)
	public void testcase3() {
		// TODO Auto-generated method stub
		System.out.println("First test case started");
		loadUrl("https://adactinhotelapp.com/index.php");

		Assert.assertTrue(false);
		
		POJOLogin p = new POJOLogin();

		type(p.getUsern(), "advay");//username box is not yt developed
		Assert.assertTrue(p.getUsern().getAttribute("value").equals("advay"));
		type(p.getPassw(), "advay123456");
		click(p.getLoginbtn());
	}
	@Test(retryAnalyzer=FailedRerun.class)
	public void testcase4() {
		// TODO Auto-generated method stub
		System.out.println("First test case started");
		loadUrl("https://adactinhotelapp.com/index.php");

		Assert.assertTrue(driver.getCurrentUrl().equals("https://adactinhot.com/index.php"));
		
		POJOLogin p = new POJOLogin();

		type(p.getUsern(), "advay");//username box is not yt developed
		Assert.assertTrue(p.getUsern().getAttribute("value").equals("advay"));
		type(p.getPassw(), "!!!!!!!!");
		click(p.getLoginbtn());
	}
	
	@AfterClass
	public  void closeBroser() {

	}
	

	@BeforeMethod(alwaysRun = true)
	public void executionStarttime() {
		launchBrowser();

	}

	@AfterMethod
	public void executionEndtime() {
		
		quitwindow();

	}

}
