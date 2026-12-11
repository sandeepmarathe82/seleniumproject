package com.qa.listeners;
import com.qa.config.ConfigReader;import org.testng.*;
public class RetryAnalyzer implements IRetryAnalyzer {private int attempts=0;public boolean retry(ITestResult result){int max=ConfigReader.integer("retryCount",0);if(attempts<max){attempts++;return true;}return false;}}
