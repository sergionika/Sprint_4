package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;



public class MainPage {
    private WebDriver driver;

    private By headOrderButton = By.xpath("//button[@class='Button_Button__ra12g']");
    private By secondOrderButton = By.xpath("//button[@class='Button_Button__ra12g Button_Middle__1CSJM']");

    public MainPage(WebDriver driver){
        this.driver = driver;
    }

    public void clickQuestionButton(String idFaq){
        WebElement element = driver.findElement(By.id(idFaq));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", element);
        driver.findElement(By.id(idFaq)).click();
    }

    public String getAnswerText(String idAnswer){
        String text = driver.findElement(By.id(idAnswer)).getText();
        return text;
    }

    public void clickHeadOrderButton(){
        //Добавить проверку на присутствие кнопки или работоспособность
        driver.findElement(headOrderButton).click();
    }

    public void clickSecondOrderButton(){
        driver.findElement(secondOrderButton).click();
    }
}