package Tests;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class NdosiTests extends Base {
    @Test
    public void verifyHomePageIsDisplayedTests() {
        homePage.verifyHomePageIsDisplayed();
    }

    @Test(dependsOnMethods = "verifyHomePageIsDisplayedTests")
    public void clickLearningMaterialTests() {
        homePage.clickLearningMaterial();
    }

    @Test(dependsOnMethods = "clickLearningMaterialTests")
    public void verifyLoginPageIsDisplayedTests() {
        loginPage.verifyLoginPageIsDisplayed();
    }

    @Test(dependsOnMethods = "verifyLoginPageIsDisplayedTests")
    public void enterEmailAddressTests() {
        loginPage.enterEmailAddress("testworkallettah@gmail.com");
    }

    @Test(dependsOnMethods = "enterEmailAddressTests")
    public void enterPasswordTests() {
        loginPage.enterPassword("Testing@1234");
    }

    @Test(dependsOnMethods = "enterPasswordTests")
    public void clickLoginButton() {
        loginPage.clickSignInButton();
    }

    public void clickSignInButtonTests() {
        loginPage.clickSignInButton();
    }

    public void verifySignupPageIsDisplayedTests() {
        signupPage.verifySignupPageIsDisplayed();
    }

    public void enterFirstNameTests() {
        signupPage.enterFirstName("Test");
    }

    public void enterLastNameTests() {
        signupPage.enterLastName("Allettah");
    }

    public void enterEmailTests() {
        signupPage.enterEmail("testworkallettah@gmail.com");
    }

    public void enterPasswordTests1() {
        signupPage.enterPassword("Testing@1234");
    }

    public void enterPasswordTests2() {
        signupPage.enterConfirmPassword("Testing@1234");
    }

    public void clickRegisterButtonTests() {
        signupPage.clickRegisterButton();
    }
    public void verifyLandingPageIsDisplayedTests() {
        landingPage.verifyLandingPageIsDisplayed();
    }

    @AfterTest
    public void closeBrowser() {
        driver.quit();
    }

}
