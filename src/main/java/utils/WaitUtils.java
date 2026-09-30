package utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class WaitUtils {
    private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(10);

    private WaitUtils() {
    }

    public static WebElement visible(WebDriver driver, By locator) {
        return new WebDriverWait(driver, DEFAULT_TIMEOUT)
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement clickable(WebDriver driver, By locator) {
        return new WebDriverWait(driver, DEFAULT_TIMEOUT)
                .until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static void click(WebDriver driver, By locator) {
        click(driver, clickable(driver, locator));
    }

    public static void click(WebDriver driver, WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    public static void enterText(WebDriver driver, By locator, String value) {
        WebElement field = visible(driver, locator);
        field.clear();
        field.sendKeys(value);
        if (!value.equals(field.getAttribute("value"))) {
            ((JavascriptExecutor) driver).executeScript(
                    "const input = arguments[0];"
                            + "const setter = Object.getOwnPropertyDescriptor(HTMLInputElement.prototype, 'value').set;"
                            + "setter.call(input, arguments[1]);"
                            + "input.dispatchEvent(new Event('input', { bubbles: true }));"
                            + "input.dispatchEvent(new Event('change', { bubbles: true }));",
                    field, value);
        }
    }

    public static void urlContains(WebDriver driver, String fragment) {
        new WebDriverWait(driver, DEFAULT_TIMEOUT)
                .until(ExpectedConditions.urlContains(fragment));
    }
}
