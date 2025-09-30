package Tests;

import Pages.HomePage;
import Pages.LandingPage;
import Pages.LoginPage;
import Pages.SignUpPage;
import Utils.BrowserFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class Base {
    BrowserFactory browserFactory = new BrowserFactory();
    final WebDriver driver = browserFactory.startBrowser("chrome", "https://www.ndosiautomation.co.za/");
    HomePage homePage= PageFactory.initElements(driver,HomePage.class);
    LoginPage loginPage= PageFactory.initElements(driver, LoginPage.class);
    SignUpPage signupPage= PageFactory.initElements(driver, SignUpPage.class);
    LandingPage landingPage= PageFactory.initElements(driver, LandingPage.class);



}
