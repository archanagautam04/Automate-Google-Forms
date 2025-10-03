package demo.wrappers;

import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeoutException;
import java.util.logging.Logger;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.Select;

public class Wrappers {

//     private static final Logger logger = Logger.getLogger(Wrappers.class.getName());

//     private static WebDriverWait getWait(WebDriver driver) {
//         return new WebDriverWait(driver, Duration.ofSeconds(10));
//     }
// public static WebElement waitForElementVisible(WebDriver driver, By locator, int timeoutInSeconds) {
//     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
//     return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
// }

//     public static void navigateToURL(WebDriver driver, String url) {
//         logger.info("Navigating to: " + url);
//         driver.get(url);
//     }

//     public static void enterText(WebDriver driver, By locator, String text) {
//         WebElement element = getWait(driver).until(ExpectedConditions.visibilityOfElementLocated(locator));
//         element.clear();
//         element.sendKeys(text);
//     }

//     public static void selectRadioOption(WebDriver driver, By locator, int index) {
//         List<WebElement> options = driver.findElements(locator);
//         options.get(index).click();
//     }

//     public static void selectMultipleCheckBox(WebDriver driver, String... labels) {
//         for (String label : labels) {
//             By checkboxLocator = By.xpath("//div[@role='checkbox' and @aria-label='" + label + "']");
//             WebElement checkbox = driver.findElement(checkboxLocator);
//             if (!"true".equals(checkbox.getAttribute("aria-checked"))) {
//                 checkbox.click();
//             }
//         }
//     }

//     public static void selectDropdownOptionByText(WebDriver driver, By locator, String text) {
//     WebDriverWait wait = getWait(driver);

//     // 1. Click the dropdown to expand it
//     WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(locator));
//     dropdown.click();

//     // 2. Wait for the dropdown options container to become visible
//     //    Google Forms uses role="option" for choices
//     By optionLocator = By.xpath("//div[@role='option']//span[text()='" + text + "']");
//     WebElement option = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));

//     // 3. Click the desired option
//     option.click();
// }

//     public static void enterDynamicDate(WebDriver driver, By locator) {
//         LocalDate sevenDaysAgo = LocalDate.now().minusDays(7);
//         String formattedDate = sevenDaysAgo.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
//         WebElement element = getWait(driver).until(ExpectedConditions.elementToBeClickable(locator));
//         element.sendKeys(formattedDate);
//     }

//     public static void clickSubmitButton(WebDriver driver) {
//         WebElement submitBtn = getWait(driver).until(ExpectedConditions
//             .elementToBeClickable(By.xpath("//div[@role='button']//span[text()='Submit']")));
//         submitBtn.click();
//     }

//     public static String getSuccessMessage(WebDriver driver) {
//     WebDriverWait wait = getWait(driver);
//     By successMessageLocator = By.cssSelector("div.vHW8K");
    
//     WebElement message = wait.until(
//         ExpectedConditions.visibilityOfElementLocated(successMessageLocator)
//     );
//     return message.getText();
// }



//     public static String getCurrentEpoch() {
//         return Long.toString(Instant.now().getEpochSecond());
//     }
}
