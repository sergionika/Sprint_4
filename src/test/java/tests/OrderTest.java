package tests;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class OrderTest extends BaseUITest{
    private final String firstName;
    private final String lastName;
    private final String addressOrder;
    private final String stationName;
    private final int indexStation;
    private final String phoneNumber;

    public OrderTest(String firstName, String lastName, String addressOrder, String stationName, int indexStation, String phoneNumber){
        this.firstName = firstName;
        this.lastName = lastName;
        this.addressOrder = addressOrder;
        this.stationName = stationName;
        this.indexStation = indexStation;
        this.phoneNumber = phoneNumber;
    }

    @Parameterized.Parameters
    public static Object[][] fillForm(){
        return new Object[][]{
                {"Иван", "Петров", "Москва, ул. Тверская, д. 10, кв. 5", "Тверская", 0, "89991234567"},
                {"Алексей", "Смирнов", "Москва, пр-т Мира, д. 45", "Проспект Мира", 1, "89161234567"},
        };
    }

    @Test
    public void checkTheOrderFunction(){
        mainPage.clickHeadOrderButton();
        orderPage.fillFieldsFirstBlock(firstName, lastName, addressOrder, stationName, indexStation, phoneNumber);
        orderPage.clickThenButton();
        orderPage.fillFieldsSecondBlock();
        orderPage.clickReserveButton();
        orderPage.clickConfirmOrderButtonYes();
        assertTrue(orderPage.getSuccessOrderText().contains("Заказ оформлен"));
    }
}