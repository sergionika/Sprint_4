package tests;

import org.junit.Test;

import static org.junit.Assert.assertTrue;

public class SecondOrderButtonTest extends BaseUITest{
    @Test
    public void checkWorkingButton(){
        mainPage.clickSecondOrderButton();
        assertTrue(orderPage.isPageOpened());
    }
}
