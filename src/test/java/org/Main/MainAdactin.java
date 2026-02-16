package org.Main;

import java.io.IOException;
import java.util.Date;

import org.BaseClass.Base1;
import org.POJO.POJORegister;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.WebElement;

public class MainAdactin extends Base1 {

	@BeforeClass
	public static void openBrowser() {
		launchBrowser();

	}

	@Before
	public  void startTime() {

		Date d = new Date();
		System.out.println(d);
	}

	@After
	public void endTime() {

		Date d = new Date();
		System.out.println(d);
	}

	@Test
	public  void testcase1() {
		loadUrl("https://adactinhotelapp.com/Register.php");
		POJORegister p = new POJORegister();

		WebElement usern = p.getUsern();
		WebElement passw = p.getPassw();
		WebElement repass = p.getRepass();
		WebElement fullname = p.getFullname();
		WebElement email = p.getEmail();
		WebElement box = p.getBox();
		WebElement submitbtn = p.getsubmitbtn();
		type(usern, "Rithanyaa");
		type(passw, "1234");
		type(repass, "1234");
		type(fullname, "Rithanyaa");
		type(email, "Rit@gmail.com");

	
	}
	@Test
	public  void testcase2() {
		loadUrl("https://adactinhotelapp.com/Register.php");
		POJORegister p = new POJORegister();

		WebElement usern = p.getUsern();
		WebElement passw = p.getPassw();
		WebElement repass = p.getRepass();
		WebElement fullname = p.getFullname();
		WebElement email = p.getEmail();
		WebElement box = p.getBox();
		WebElement submitbtn = p.getsubmitbtn();
		type(usern, "Rithanyaa");
		type(passw, "1234");
		type(repass, "1234");
		type(fullname, "Rithanyaa");
		type(email, "Ritmail.com");

	
	}
	@Test
	public  void testcase3() {
		loadUrl("https://adactinhotelapp.com/Register.php");
		POJORegister p = new POJORegister();

		WebElement usern = p.getUsern();
		WebElement passw = p.getPassw();
		WebElement repass = p.getRepass();
		WebElement fullname = p.getFullname();
		WebElement email = p.getEmail();
		WebElement box = p.getBox();
		WebElement submitbtn = p.getsubmitbtn();
		type(usern, "Rithanyaa");
		type(passw, "");
		type(repass, "1234");
		type(fullname, "Rithanyaa");
		type(email, "Rit@gmail.com");

	
	}
	@Test
	public  void testcas4() {
		loadUrl("https://adactinhotelapp.com/Register.php");
		POJORegister p = new POJORegister();

		WebElement usern = p.getUsern();
		WebElement passw = p.getPassw();
		WebElement repass = p.getRepass();
		WebElement fullname = p.getFullname();
		WebElement email = p.getEmail();
		WebElement box = p.getBox();
		WebElement submitbtn = p.getsubmitbtn();
		type(usern, "Rithanyaa");
		type(passw, "1234");
		type(repass, "1234");
		type(fullname, "Rithanyaa");
		type(email, "Rit@gmail.com");

	
	}

	@AfterClass
	public static void closebrwoser() {
		quitwindow();	}
}
