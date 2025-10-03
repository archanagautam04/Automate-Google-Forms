package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import java.time.Duration;   
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.logging.Level;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */
@Test
public void testCase01() throws InterruptedException {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    // Navigate to the Google Form
    driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");    
    System.out.println("Form opened successfully.");

    WebElement nameField = wait.until(ExpectedConditions.elementToBeClickable(
        By.xpath("//*[@id='mG61Hd']/div[2]/div/div[2]/div[1]/div/div/div[2]/div/div[1]")
    ));
    nameField.click();
    System.out.println("Name added successfully.");

    driver.findElement(By.xpath("//*[@id='mG61Hd']/div[2]/div/div[2]/div[1]/div/div/div[2]/div/div[1]/div/div[1]/input"))
          .sendKeys("Crio Learner");
    
    WebElement messageBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//*[@id='mG61Hd']/div[2]/div/div[2]/div[2]/div/div/div[2]/div/div[1]/div[2]/textarea")
    ));
    long epoch = System.currentTimeMillis() / 1000;
    String message = "I want to be the best QA Engineer! 1710572021 " + epoch;
    messageBox.sendKeys(message);
    System.out.println(" message filled successfully.");

    WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
    By.xpath("//*[@id='i16']/div[3]/div")));
    option.click();
    System.out.println("Option clicked successfully.");


    driver.findElement(By.xpath("//*[@id='mG61Hd']/div[2]/div/div[2]/div[4]/div/div/div[2]/div[1]/div[2]/label")).click();
    driver.findElement(By.xpath("//*[@id='mG61Hd']/div[2]/div/div[2]/div[4]/div/div/div[2]/div[1]/div[3]/label")).click();
    driver.findElement(By.xpath("//*[@id='mG61Hd']/div[2]/div/div[2]/div[4]/div/div/div[2]/div[1]/div[4]/label")).click();
    Thread.sleep(3000);
    System.out.println("Selected Successfully.");

    driver.findElement(By.xpath("//*[@id='mG61Hd']/div[2]/div/div[2]/div[5]/div/div/div[2]/div/div[1]/div[1]/div[1]"))
          .click();
    Thread.sleep(3000);
    driver.findElement(By.xpath("//*[@id='mG61Hd']/div[2]/div/div[2]/div[5]/div/div/div[2]/div/div[2]/div[4]/span")).click();
    Thread.sleep(3000);

    driver.findElement(By.xpath("//*[@id='mG61Hd']/div[2]/div/div[2]/div[6]/div/div/div[2]/div/div/div[2]/div[1]/div/div[1]/input"))
      .sendKeys("08/19/2025");
    Thread.sleep(2000);

    driver.findElement(By.xpath("//*[@id='mG61Hd']/div[2]/div/div[2]/div[7]/div/div/div[2]/div/div[1]/div[2]/div[1]/div/div[1]/input"))
          .sendKeys("07");
    Thread.sleep(3000);

    driver.findElement(By.xpath("//*[@id='mG61Hd']/div[2]/div/div[2]/div[7]/div/div/div[2]/div/div[3]/div/div[1]/div/div[1]/input")).sendKeys("30");
    Thread.sleep(3000);
    System.out.println("Form opened successfully.");
    System.out.println("Time added successfully.");

    WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(
    By.xpath("//span[text()='Submit']")));
    submitBtn.click();
    System.out.println("Form submitted successfully with explicit wait.");
    String successMsg = driver.findElement(By.xpath("/html/body/div[1]/div[2]/div[1]/div")).getText();
    System.out.println("Thanks for your response, automation wizard! " + successMsg);
    System.out.println("Form submitted successfully.");
    System.out.println(" successfully submitted.");
}


     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}