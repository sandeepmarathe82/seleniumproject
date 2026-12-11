package com.qa.tests.ui;
import com.qa.base.BaseTest;import com.qa.driver.DriverFactory;import com.qa.pages.LoginPage;import org.testng.Assert;import org.testng.annotations.Test;
public class LoginTest extends BaseTest {@Test(groups={"smoke","ui"},description="Valid user can log in")public void validLogin(){new LoginPage().login("standard_user","secret_sauce");Assert.assertTrue(DriverFactory.getDriver().getCurrentUrl().contains("inventory.html"),"Expected inventory page after login");}}
