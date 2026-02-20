package com.bstackdemo.utils;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {

	private WebDriver driver;
	private WebDriverWait wait;

	public WaitUtils(WebDriver driver, int timeoutSeconds) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
	}

	// Wait for element visibility
	public WebElement waitForVisibility(WebElement element) {
		return wait.until(ExpectedConditions.visibilityOf(element));
	}

	// Wait for element clickable
	public WebElement waitForClickable(WebElement element) {
		return wait.until(ExpectedConditions.elementToBeClickable(element));
	}

	// Wait for element invisibility
	public boolean waitForInvisibility(WebElement element) {
		return wait.until(ExpectedConditions.invisibilityOf(element));
	}

	// Wait for text in element
	public boolean waitForText(WebElement element, String text) {
		return wait.until(ExpectedConditions.textToBePresentInElement(element, text));
	}

	// Wait for page title
	public boolean waitForTitleContains(String title) {
		return wait.until(ExpectedConditions.titleContains(title));
	}
}
