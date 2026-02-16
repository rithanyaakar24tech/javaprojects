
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

	public class RegisterNew extends Base1 {

		@BeforeClass
		public static void openBrowser() {
			launchBrowser();

		}

		

		@Test
		public  void testcase1() {
			loadUrl("https://adactinhotelapp.com/Register.php");
			POJORegister p = new POJORegister();
			type(p.getUsern(), "Rithanyaa");
			type(p.getPassw(), "1234");
			type(p.getRepass(), "1234");
			type(p.getFullname(), "Rithanyaa");
			type(p.getEmail(), "Rit@gmail.com");
           click(p.getsubmitbtn());
           click(p.getBox());
		}
		@Test
		public  void testcase2() {
			loadUrl("https://adactinhotelapp.com/Register.php");
			POJORegister p = new POJORegister();
			type(p.getUsern(), " ");
			type(p.getPassw(), " ");
			type(p.getRepass(), "1234");
			type(p.getFullname(), "Rithanyaa");
			type(p.getEmail(), "Rit@gmail.com");
           click(p.getsubmitbtn());
           click(p.getBox());
		}
		@Test
		public  void testcase3() {
			loadUrl("https://adactinhotelapp.com/Register.php");
			POJORegister p = new POJORegister();
			type(p.getUsern(), "Rithanyaa@@@@");
			type(p.getPassw(), "1234");
			type(p.getRepass(), "1234888888888");
			type(p.getFullname(), "Rithanyaa");
			type(p.getEmail(), "Rit@gmail.com");
           click(p.getsubmitbtn());
           click(p.getBox());
		}
		@Test
		public  void testcase4() {
			loadUrl("https://adactinhotelapp.com/Register.php");
			POJORegister p = new POJORegister();
			type(p.getUsern(), "Rithanyaa");
			type(p.getPassw(), "123456");
			type(p.getRepass(), "123456");
			type(p.getFullname(), "Rithanyaa");
			type(p.getEmail(), "rithanyaakar24@gmail.com");
           click(p.getsubmitbtn());
           click(p.getBox());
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

		@AfterClass
		public static void closebrowser() {
			//quitwindow();	
			
			}
	}


