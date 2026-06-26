package testCode;
import java.nio.file.Paths;
import java.util.Arrays;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Page.ScreenshotOptions;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.ScreenshotCaret;

public class LearnScreenShots {

	public static void main(String[] args) {
		// TODO Auto-generated method stub	
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		Page page = browser.newPage();
		page.navigate("https://www.testmuai.com/selenium-playground/simple-form-demo/");
		System.out.println(page.title());
		
		
		// ScreenShot
		ScreenshotOptions screenshotOptions =new ScreenshotOptions();		
		page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("./snaps/src.png")));
		
		// Full Page Screenshot
		page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("./snaps/fullPage.jpg")).setFullPage(true));
		
		//Locator Screenshot
		Locator bookBtn=page.locator("(//button[text()='Book a Demo'])[1]");
		bookBtn.screenshot(new Locator.ScreenshotOptions().setPath(Paths.get("./snaps/Locators.png")));
		//region
		Locator header=page.locator("#chfw-header");
        header.screenshot(new Locator.ScreenshotOptions().setPath(Paths.get("./snaps/region.png")));
		
		//Masking screenshot 
	     Locator input=page.locator("input#user-message");
	     input.type("Something");
	     input.scrollIntoViewIfNeeded();
	     page.screenshot(new ScreenshotOptions().setPath(Paths.get("./snaps/input.png")).setFullPage(false).setMask(Arrays.asList(input))
	     );
        		
		// Caret show/hide
	    Locator input1=page.locator("id=sum1");	    
	    input1.scrollIntoViewIfNeeded(); 
		input1.click();
		page.screenshot(new ScreenshotOptions().setCaret(ScreenshotCaret.HIDE).setPath(Paths.get("./snaps/caretHIDE.png")));
		page.screenshot(new ScreenshotOptions().setCaret(ScreenshotCaret.INITIAL).setPath(Paths.get("./snaps/caretINITIAL.png")));

		
		
		browser.close();
		playwright.close();
		

	}

	
	}


