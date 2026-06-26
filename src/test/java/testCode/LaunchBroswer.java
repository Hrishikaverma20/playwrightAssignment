package testCode;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LaunchBroswer {

	public static void main(String[] args) {

		// Playwright starts and becomes ready to control browsers.
		Playwright playwright = Playwright.create();
		// chromium() chooses the Chromium engine (used by Chrome and Edge)
		// launch() opens a browser instance.
		// setHeadless(false) makes the browser visible.			
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));	
		BrowserContext context=browser.newContext();
		Page page = context.newPage(); 	// A Page represents a browser tab.
		page.navigate("https://ecommerce-playground.lambdatest.io/index.php");
		System.out.println("Page Title :" + page.title());	
		
		// page.waitForTimeout(2000); // This keeps the browser open so you can see it.	
		
		Locator myAccount = page.locator("//a[@role='button']//span[@class='title'][normalize-space()='My account']");
		myAccount.hover();
		page.locator("//a[contains(.,'Login')][1]").click();
		assertThat(page).hasTitle("Account Login");
		page.getByPlaceholder("E-Mail Address").type("hrishikaverma2000@gmail.com");
		page.getByPlaceholder("Password").type("Test@123");
		page.locator("//input[@value='Login']").click();
		assertThat(page).hasTitle("My Account");
        page.close();
		browser.close();
		playwright.close();

	}
}