package com.qa.reporting;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import java.io.File;
public final class ExtentManager {private static ExtentReports extent;private ExtentManager(){} public static synchronized ExtentReports get(){if(extent==null){new File("reports").mkdirs();ExtentSparkReporter spark=new ExtentSparkReporter("reports/ExtentReport.html");spark.config().setDocumentTitle("Automation Report");spark.config().setReportName("UI and API Test Results");extent=new ExtentReports();extent.attachReporter(spark);extent.setSystemInfo("Framework","Selenium Java TestNG");extent.setSystemInfo("Java",System.getProperty("java.version"));extent.setSystemInfo("OS",System.getProperty("os.name"));}return extent;}}
