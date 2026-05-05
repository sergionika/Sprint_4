package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderPage {
    private final WebDriver driver;

    private final By header = By.xpath("//div[text()='Для кого самокат']");

    private final By placeholderFirstName = By.xpath("//input[@placeholder='* Имя']");
    private final By placeholderLastName = By.xpath("//input[@placeholder='* Фамилия']");
    private final By placeholderAddress = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    private final By placeholderStation = By.xpath("//input[@placeholder='* Станция метро']");
    private final By placeholderPhoneNumber = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    private final By thenButton = By.xpath("//button[contains(text(),'Далее')]");
    private final By[] stationFromList = {
            By.xpath("//div[text()='Тверская']"),
            By.xpath("//div[text()='Проспект Мира']")
    };

    private final By placeholderDateOrder = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    private final By dateOrder = By.xpath("//div[@aria-label='Choose воскресенье, 31-е мая 2026 г.']");
    private final By placeholderRentPeriod = By.className("Dropdown-control");
    private final By rentPeriod = By.xpath("//div[@role='option'][contains(text(),'сутки')]");
    private final By reserveButton= By.xpath("//button[@class='Button_Button__ra12g Button_Middle__1CSJM']");
    private final By yesButton = By.xpath("//button[contains(text(),'Да')]");
    private final By successOrderText = By.xpath("//div[contains(@class,'Order_ModalHeader')]");



    public OrderPage(WebDriver driver){
        this.driver = driver;
    }

    public void fillFieldsFirstBlock(String firstName,
                                      String lastName,
                                      String address,
                                      String stationName,
                                      int index,
                                      String phoneNumber){
        driver.findElement(placeholderFirstName).sendKeys(firstName);
        driver.findElement(placeholderLastName).sendKeys(lastName);
        driver.findElement(placeholderAddress).sendKeys(address);
        driver.findElement(placeholderStation).sendKeys(stationName);
        driver.findElement(stationFromList[index]).click();
        driver.findElement(placeholderPhoneNumber).sendKeys(phoneNumber);
    }

    public void clickThenButton(){
        driver.findElement(thenButton).click();
    }

    public void fillFieldsSecondBlock(){
        driver.findElement(placeholderDateOrder).click();
        driver.findElement(dateOrder).click();
        driver.findElement(placeholderRentPeriod).click();
        driver.findElement(rentPeriod).click();
    }

    public void clickReserveButton(){
        driver.findElement(reserveButton).click();
    }

    public void clickConfirmOrderButtonYes(){
        driver.findElement(yesButton).click();
    }

    public String getSuccessOrderText() {
        return driver.findElement(successOrderText).getText();
    }

    public boolean isPageOpened() {
        return new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(header))
                .isDisplayed();
    }
}