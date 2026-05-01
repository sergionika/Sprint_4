package tests;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.By;

import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class OrderTest extends BaseUITest{
    private final String firstName;
    private final String lastName;
    private final String addressOrder;
    private final String metroStation;
    private final String phoneNumber;

    public OrderTest(String firstName, String lastName, String addressOrder, String metroStation, String phoneNumber){
        this.firstName = firstName;
        this.lastName = lastName;
        this.addressOrder = addressOrder;
        this.metroStation = metroStation;
        this.phoneNumber = phoneNumber;
    }

    @Parameterized.Parameters
    public static Object[][] fillForm(){
        return new Object[][]{
                {"Иван", "Петров", "Москва, ул. Тверская, д. 10, кв. 5", "Тверская", "89991234567"},
                {"Алексей", "Смирнов", "Москва, пр-т Мира, д. 45", "Проспект Мира", "89161234567"},
        };
    }

    @Test
    public void checkTheOrderFunction(){
        mainPage.clickHeadOrderButton();
        orderPage.fillFieldsFirstBlock(firstName, lastName, addressOrder, metroStation, phoneNumber);
        orderPage.clickThenButton();
        orderPage.fillFieldsSecondBlock();
        orderPage.clickReserveButton();
        orderPage.clickConfirmOrderButtonYes();
        assertTrue(orderPage.getSuccessOrderText().contains("Заказ оформлен"));
    }
}