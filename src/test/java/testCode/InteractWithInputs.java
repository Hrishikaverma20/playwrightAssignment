package testCode;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Page.GetByRoleOptions;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class InteractWithInputs {

	public static void main(String[] args) {
		try(Playwright playwright = Playwright.create()){
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		BrowserContext context = browser.newContext();
		Page page = context.newPage();
		page.navigate("https://www.lambdatest.com/selenium-playground/simple-form-demo");
		Locator input =page.getByPlaceholder("Please enter your Message");
	    input.fill("Hi QA Tester");
		System.out.println(input.inputValue());
		page.getByRole(AriaRole.BUTTON,new GetByRoleOptions().setName("Get Checked Value")).click();
		System.out.println(page.getByRole(AriaRole.BUTTON,new GetByRoleOptions().setName("Get Checked Value")).count());
		Locator message = page.locator("#message");
        page.waitForTimeout(10000);
		System.out.println("Message text = '" + message.textContent() + "'");
		System.out.println("Visible = " + message.isVisible());
		
		//page.pause();
		
		assertThat(message).isVisible();
		assertThat(message).hasText("Hi QA Tester");

		page.close();
		context.close();
		playwright.close();
		
		
		
		
	}

}
	}
