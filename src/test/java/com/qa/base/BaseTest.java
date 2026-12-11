package com.qa.base;
import com.qa.config.ConfigReader;import com.qa.driver.DriverFactory;import org.apache.logging.log4j.LogManager;import org.apache.logging.log4j.Logger;import org.testng.annotations.*;
public class BaseTest {protected final Logger log=LogManager.getLogger(getClass());@BeforeMethod(alwaysRun=true)public void setUp(){DriverFactory.createDriver();String url=ConfigReader.get("baseUrl","https://www.saucedemo.com");log.info("Opening {}",url);DriverFactory.getDriver().get(url);}@AfterMethod(alwaysRun=true)public void tearDown(){DriverFactory.quitDriver();}}
