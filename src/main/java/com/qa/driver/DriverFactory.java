package com.qa.driver;
import com.qa.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.firefox.*;
import org.openqa.selenium.edge.*;
import java.time.Duration;
import java.util.Locale;
public final class DriverFactory {
 private static final ThreadLocal<WebDriver> TL=new ThreadLocal<>(); private DriverFactory(){}
 public static void createDriver(){if(TL.get()!=null)return;String b=ConfigReader.get("browser","chrome").toLowerCase(Locale.ROOT);boolean h=ConfigReader.bool("headless",false);WebDriver d=switch(b){case "chrome"->{ChromeOptions o=new ChromeOptions();if(h)o.addArguments("--headless=new");o.addArguments("--window-size=1920,1080");yield new ChromeDriver(o);}case "firefox"->{FirefoxOptions o=new FirefoxOptions();if(h)o.addArguments("-headless");yield new FirefoxDriver(o);}case "edge"->{EdgeOptions o=new EdgeOptions();if(h)o.addArguments("--headless=new");o.addArguments("--window-size=1920,1080");yield new EdgeDriver(o);}default->throw new IllegalArgumentException("Unsupported browser: "+b);};d.manage().timeouts().implicitlyWait(Duration.ZERO);d.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));d.manage().timeouts().scriptTimeout(Duration.ofSeconds(30));try{d.manage().window().maximize();}catch(Exception ignored){}TL.set(d);}
 public static WebDriver getDriver(){WebDriver d=TL.get();if(d==null)throw new IllegalStateException("No WebDriver for current thread");return d;}
 public static void quitDriver(){WebDriver d=TL.get();try{if(d!=null)d.quit();}finally{TL.remove();}}
}
