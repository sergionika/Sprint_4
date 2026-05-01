package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class OrderPage {
    private final WebDriver driver;

    private final By placeholderFirstName = By.xpath("//input[@placeholder='* Имя']");
    private final By placeholderLastName = By.xpath("//input[@placeholder='* Фамилия']");
    private final By placeholderAddress = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    private final By placeholderStation = By.xpath("//input[@placeholder='* Станция метро']");
    private final By placeholderPhoneNumber = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    private final By thenButton = By.xpath("//button[contains(text(),'Далее')]");

    private final By placeholderDateOrder = By.xpath("phoneNumber");
    private final By dateOrder = By.xpath("//div[@aria-label='Choose воскресенье, 3-е мая 2026 г.']");
    private final By placeholderRentPeriod = By.className("Dropdown-control");
    private final By rentPeriod = By.xpath("//div[@role='option'][contains(text(),'сутки')]");
    private final By reserveButton= By.cssSelector(".Button_Button__ra12g.Button_Middle__1CSJM");
    private final By yesButton = By.xpath("//button[contains(text(),'Да')]");
    private final By successOrderText = By.xpath("//div[contains(text(), 'Заказ оформлен')]");

    public OrderPage(WebDriver driver){
        this.driver = driver;
    }

    public void fillFieldsFirstBlock(String firstName,
                                      String lastName,
                                      String address,
                                      String stationName,
                                      String phoneNumber){
        driver.findElement(placeholderFirstName).sendKeys(firstName);
        driver.findElement(placeholderLastName).sendKeys(lastName);
        driver.findElement(placeholderAddress).sendKeys(address);
        driver.findElement(placeholderStation).sendKeys(stationName);
        WebElement inputStation = driver.findElement(placeholderStation);
        inputStation.sendKeys(stationName);
        inputStation.sendKeys(Keys.ENTER);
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
}

