package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LandingPage {
    WebDriver driver;
    public LandingPage(WebDriver driver) {
        this.driver = driver;
    }
    @FindBy(id = "practice-heading")
  WebElement practiceHeading_id;
    @FindBy(id = "tab-btn-web")
    WebElement webTab_id;
    @FindBy(id = "deviceType")
    WebElement deviceTypeDropdown_id;
    @FindBy(id = "deviceSelect")
    WebElement deviceSelect_id;
    @FindBy(id = "brand")
    WebElement brandDropdown_id;
    @FindBy(id = "brandSelect")
    WebElement brandSelect_id;
    @FindBy(id = "storage-256GB")
    WebElement storageOption_id;
    @FindBy(id = "color")
    WebElement colorDropdown_id;
    @FindBy(id = "colorSelect")
    WebElement colorSelect_id;
    @FindBy(id = "quantity")
    WebElement quantityField_id;
    @FindBy (id = "address")
    WebElement addressField_id;
    @FindBy(id = "inventory-next-btn")
    WebElement nextButton_id;
    @FindBy(id = "shipping-option-express")
    WebElement expressShippingOption_id;
    @FindBy(id = "warranty-1yr")
    WebElement oneYearWarrantyOption_id;
    @FindBy(id = "add-to-cart-btn")
    WebElement addToCartButton_id;
    @FindBy(id = "review-cart-btn")
    WebElement reviewCartButton_id;
    @FindBy(id = "cart-grand-total")
    WebElement grandTotal_id;
    @FindBy(id = "confirm-cart-btn")
    WebElement confirmCartButton_id;
    @FindBy(id = "cancel-cart-btn")
    WebElement cancelCartButton_id;
    @FindBy(id = "view-history-btn")
    WebElement viewHistoryButton_id;
    @FindBy(id = "invoice-history-title")
    WebElement invoiceHistoryTitle_id;
    @FindBy(id = "close-invoice-history-btn")
    WebElement closeInvoiceHistoryButton_id;

    public void verifyLandingPageIsDisplayed() {
        practiceHeading_id.isDisplayed();
    }
    public void selectWebTab() {
        webTab_id.click();
    }
    public void selectDeviceType(String deviceType) {
        deviceTypeDropdown_id.click();
        deviceSelect_id.sendKeys(deviceType);
    }
    public void selectBrand(String brand) {
        brandDropdown_id.click();
        brandSelect_id.sendKeys(brand);
    }
    public void selectStorageOption() {
        storageOption_id.click();
    }
    public void selectColor(String color) {
        colorDropdown_id.click();
        colorSelect_id.sendKeys(color);
    }
    public void enterQuantity(String quantity) {
        quantityField_id.clear();
        quantityField_id.sendKeys(quantity);
    }
    public void enterAddress(String address) {
        addressField_id.clear();
        addressField_id.sendKeys(address);
    }
    public void clickNextButton() {
        nextButton_id.click();
    }
    public void selectExpressShippingOption() {
        expressShippingOption_id.click();
    }
    public void selectOneYearWarrantyOption() {
        oneYearWarrantyOption_id.click();
    }
    public void clickAddToCartButton() {
        addToCartButton_id.click();
    }
    public void clickReviewCartButton() {
        reviewCartButton_id.click();
    }
    public void verifyGrandTotalIsDisplayed() {
        grandTotal_id.isDisplayed();
    }
    public void verifyConfirmCartButtonIsDisplayed() {
        confirmCartButton_id.isDisplayed();
    }
    public void verifyCancelCartButtonIsDisplayed() {
        cancelCartButton_id.isDisplayed();
    }
    public void clickConfirmCartButton() {
        confirmCartButton_id.click();
    }
    public void verifySuccessMessageIsDisplayed() {
        viewHistoryButton_id.isDisplayed();
    }
    public void clickViewHistoryButton() {
        viewHistoryButton_id.click();
    }
    public void verifyInvoiceHistoryIsDisplayed() {
        invoiceHistoryTitle_id.isDisplayed();
    }
    public void clickCloseInvoiceHistoryButton() {
        closeInvoiceHistoryButton_id.click();
    }

}
