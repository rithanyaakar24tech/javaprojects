package org.POJO;

import java.util.List;

import org.BaseClass.Base1;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class POJOLogin extends Base1 {
	 public POJOLogin() {
		 PageFactory.initElements(driver, this);
	 }
	 
	 @FindAll({
		 
		 @FindBy(id="username"), @FindBy(name="user")
	 })
	 private WebElement usern;


	 @FindAll
	 ({
		 @FindBy(id="password"), @FindBy(name="passrd")})
	 
		private WebElement passw ;
	 
	 
	 @FindBy(xpath="//b[text()='Invalid Login details or Your Password might have expired.']")
	 private WebElement invalidErrorText;
	 
	 public WebElement getInvalidErrorText() {
		return invalidErrorText;
	}

	 public WebElement getUsern() {
		return usern;
	}


	 @FindBy(id="login")
		private WebElement loginbtn ;
	 


	 public WebElement getPassw() {
		 return passw;
		
		 }

	 public WebElement getLoginbtn() {
		 return loginbtn;
	 }


	 
	 } 
		 
		 
	 

