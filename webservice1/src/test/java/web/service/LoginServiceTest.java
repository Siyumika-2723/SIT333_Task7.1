package web.service;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginServiceTest {

    private static final String CHROMEDRIVER_PATH =
            "C:\\Users\\Kavi\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe";

    private static final String LOGIN_HTML_PATH =
            "file:///C:/Users/Kavi/Downloads/7.1P-resources/pages/login.html";

    private void sleep(long sec) {
        try {
            Thread.sleep(sec * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private WebDriver openBrowser() {
        System.setProperty("webdriver.chrome.driver", CHROMEDRIVER_PATH);
        WebDriver driver = new ChromeDriver();
        driver.navigate().to(LOGIN_HTML_PATH);
        sleep(3);
        return driver;
    }

    private void submitForm(WebDriver driver, String username, String password, String dob) {
        WebElement ele = driver.findElement(By.id("username"));
        ele.clear();
        ele.sendKeys(username);

        ele = driver.findElement(By.id("passwd"));
        ele.clear();
        ele.sendKeys(password);

        // Click the dob field and send date parts separately
        ele = driver.findElement(By.id("dob"));
        ele.click();
        ele.sendKeys(dob);
        sleep(1);
        ele.sendKeys(Keys.TAB);
        sleep(1);

        ele = driver.findElement(By.cssSelector("[type=submit]"));
        ele.submit();
        sleep(3);
    }

    private void submitFormWithJs(WebDriver driver, String username, String password, String dob) {
        WebElement ele = driver.findElement(By.id("username"));
        ele.clear();
        ele.sendKeys(username);

        ele = driver.findElement(By.id("passwd"));
        ele.clear();
        ele.sendKeys(password);

        // Use JavaScript to set the date value directly
        org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
        js.executeScript("document.getElementById('dob').value = arguments[0];", dob);

        ele = driver.findElement(By.cssSelector("[type=submit]"));
        ele.submit();
        sleep(3);
    }

    @Test
    public void testLoginSuccess_AllCorrect() {
        WebDriver driver = openBrowser();
        // Use JavaScript to set date - most reliable method
        submitFormWithJs(driver, "ahsan", "ahsan_pass", "1990-01-15");
        String title = driver.getTitle();
        System.out.println("[FT01] Title: " + title);
        Assert.assertEquals("success", title);
        driver.close();
    }

    @Test
    public void testLoginFail_WrongUsername() {
        WebDriver driver = openBrowser();
        submitFormWithJs(driver, "wronguser", "ahsan_pass", "1990-01-15");
        String title = driver.getTitle();
        System.out.println("[FT02] Title: " + title);
        Assert.assertEquals("fail", title);
        driver.close();
    }

    @Test
    public void testLoginFail_WrongPassword() {
        WebDriver driver = openBrowser();
        submitFormWithJs(driver, "ahsan", "wrongpass", "1990-01-15");
        String title = driver.getTitle();
        System.out.println("[FT03] Title: " + title);
        Assert.assertEquals("fail", title);
        driver.close();
    }

    @Test
    public void testLoginFail_WrongDob() {
        WebDriver driver = openBrowser();
        submitFormWithJs(driver, "ahsan", "ahsan_pass", "2000-05-20");
        String title = driver.getTitle();
        System.out.println("[FT04] Title: " + title);
        Assert.assertEquals("fail", title);
        driver.close();
    }

    @Test
    public void testLoginFail_AllEmpty() {
        WebDriver driver = openBrowser();
        submitFormWithJs(driver, "", "", "");
        String title = driver.getTitle();
        System.out.println("[FT05] Title: " + title);
        Assert.assertEquals("fail", title);
        driver.close();
    }

    @Test
    public void testLoginFail_CorrectUserAndDobWrongPassword() {
        WebDriver driver = openBrowser();
        submitFormWithJs(driver, "ahsan", "bad", "1990-01-15");
        String title = driver.getTitle();
        System.out.println("[FT06] Title: " + title);
        Assert.assertEquals("fail", title);
        driver.close();
    }

    @Test
    public void testLoginFail_SqlInjectionUsername() {
        WebDriver driver = openBrowser();
        submitFormWithJs(driver, "' OR '1'='1", "ahsan_pass", "1990-01-15");
        String title = driver.getTitle();
        System.out.println("[FT07] Title: " + title);
        Assert.assertEquals("fail", title);
        driver.close();
    }

    @Test
    public void testLoginFail_DobWrongFormat() {
        WebDriver driver = openBrowser();
        submitFormWithJs(driver, "ahsan", "ahsan_pass", "15/01/1990");
        String title = driver.getTitle();
        System.out.println("[FT08] Title: " + title);
        Assert.assertEquals("fail", title);
        driver.close();
    }

    @Test
    public void testLoginFail_CaseMismatchUsername() {
        WebDriver driver = openBrowser();
        submitFormWithJs(driver, "Ahsan", "ahsan_pass", "1990-01-15");
        String title = driver.getTitle();
        System.out.println("[FT09] Title: " + title);
        Assert.assertEquals("fail", title);
        driver.close();
    }

    @Test
    public void testLoginFail_AllWrong() {
        WebDriver driver = openBrowser();
        submitFormWithJs(driver, "nobody", "nopass", "2001-01-01");
        String title = driver.getTitle();
        System.out.println("[FT10] Title: " + title);
        Assert.assertEquals("fail", title);
        driver.close();
    }
}