package com.qa.pages;
import com.qa.driver.DriverFactory;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.List;
public abstract class BasePage {
 protected final WebDriver driver=DriverFactory.getDriver(); protected final WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
 protected WebElement visible(By by){return wait.until(ExpectedConditions.visibilityOfElementLocated(by));}
 protected WebElement clickable(By by){return wait.until(ExpectedConditions.elementToBeClickable(by));}
 protected void click(By by){clickable(by).click();}
 protected void type(By by,String value){WebElement e=visible(by);e.clear();e.sendKeys(value);}
 protected String text(By by){return visible(by).getText();}
 protected boolean displayed(By by){try{return visible(by).isDisplayed();}catch(TimeoutException|NoSuchElementException e){return false;}}
 protected void select(By by,String value){new Select(visible(by)).selectByVisibleText(value);}
 protected void hover(By by){new Actions(driver).moveToElement(visible(by)).perform();}
 protected void scrollTo(By by){((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView({block:'center'});",visible(by));}
 protected void waitForUrl(String value){wait.until(ExpectedConditions.urlContains(value));}
 protected List<WebElement> all(By by){return driver.findElements(by);}
}
