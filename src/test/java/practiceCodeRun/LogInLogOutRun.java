package practiceCodeRun;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Browser.NewContextOptions;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Playwright;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import java.nio.file.Paths;

import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.RecordVideoSize;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Page.GetByRoleOptions;

public class LogInLogOutRun {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     Playwright playwright=Playwright.create();
     Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
     BrowserContext context=browser.newContext(new NewContextOptions().setRecordVideoDir(Paths.get("videos/"))
    		 .setRecordVideoSize(new RecordVideoSize(1280, 720)));
     Page page=context.newPage();
     page.navigate("https://ecommerce-playground.lambdatest.io/index.php");
     Locator myAccount=page.getByRole(AriaRole.BUTTON, new GetByRoleOptions().setName(" My account"));
     myAccount.click();
     page.getByPlaceholder("E-Mail Address").fill("hrishikaverma2000@gmail.com");
     page.getByPlaceholder("Password").fill("Test@123");
     page.getByRole(AriaRole.BUTTON, new GetByRoleOptions().setName(" Login")).click();
     page.getByRole(AriaRole.LINK, new GetByRoleOptions().setName(" Edit your account information")).click();
     page.getByPlaceholder("Last Name").clear();
     page.getByPlaceholder("Last Name").fill("Run");
     page.getByRole(AriaRole.BUTTON, new GetByRoleOptions().setName("Continue")).click();
     Locator message=page.getByText(" Success: Your account has been successfully updated.");    
     System.out.println(message.textContent());
     assertThat(message).isVisible();
     myAccount.hover();
     page.getByRole(AriaRole.LINK, new GetByRoleOptions().setName(" Logout").setExact(true)).click();
     Locator logoutHeader=page.getByRole(AriaRole.HEADING, new GetByRoleOptions().setName(" Account Logout"));
     System.out.println(logoutHeader.textContent());
     assertThat(logoutHeader).isVisible();
     page.close();
     browser.close();
	 playwright.close();	
			
		
	}

}
