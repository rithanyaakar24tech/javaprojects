package org.POJO;

	import org.BaseClass.Base1;
import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class POJORegister  extends Base1 {
	public POJORegister() {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id="username")
	private WebElement usern;

	@FindBy(id="password")
	private WebElement passw;

	@FindBy(id="re_password")
	private WebElement repass;

	@FindBy(id="full_name")
	private WebElement fullname ;

	@FindBy(id="email_add")
	private WebElement email;

	@FindBy(id="tnc_box")
	private WebElement box;
	
	@FindBy(id="Submit")
	private WebElement submitbtn;
	

	public WebElement getUsern() {
		return usern;
	}

	public WebElement getPassw() {
		return passw;
	}

	public WebElement getRepass() {
		return repass;
	}

	public WebElement getFullname() {
		return fullname;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getBox() {
		return box;
	}

	public WebElement getsubmitbtn() {
		return submitbtn;


	

	}

}