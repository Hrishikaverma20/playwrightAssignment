package testCode;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Page.GetByRoleOptions;
import com.microsoft.playwright.Playwright;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import com.microsoft.playwright.options.AriaRole;

public class LearnBrowserContext {

	public static void main(String[] args) {
		Playwright playwright = Playwright.create();
		//BrowserContext is used to create isolated browser sessions so tests don't share cookies, cache, or login data
		Browser broswer=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		BrowserContext context=broswer.newContext();
		Page page=context.newPage();
		page.navigate("https://ecommerce-playground.lambdatest.io/index.php?route=account/login");
		page.getByLabel("E-Mail Address").type("hrishikaverma2000@gmail.com");
		page.getByLabel("Password").type("Test@123");
		page.getByRole(AriaRole.BUTTON,new GetByRoleOptions().setName("Login")).click();
		Locator myAccount=page.getByText("Edit your account information");
		assertThat(myAccount).isVisible();
		Page newTab=page.context().newPage();
		newTab.navigate("https://ecommerce-playground.lambdatest.io/index.php?route=account/account");
		assertThat(myAccount).isVisible();
		newTab.close();
		context.close();
		
		// Multiple Browser Context Open
		BrowserContext context2=broswer.newContext();
		Page userPage=context2.newPage();		
		userPage.navigate("https://ecommerce-playground.lambdatest.io/index.php?route=account/account");
		
		BrowserType fireFox=playwright.firefox();
	    Page fpage=fireFox.launch(new BrowserType.LaunchOptions().setHeadless(false)).newPage();
	    
		playwright.close();
		
		
		
		
		

	}

}
