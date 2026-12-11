package com.qa.pages;
import org.openqa.selenium.By;
public class LoginPage extends BasePage {private final By username=By.id("user-name"),password=By.id("password"),login=By.id("login-button");public LoginPage enterUsername(String v){type(username,v);return this;}public LoginPage enterPassword(String v){type(password,v);return this;}public LoginPage submit(){click(login);return this;}public void login(String u,String p){enterUsername(u);enterPassword(p);submit();}}
