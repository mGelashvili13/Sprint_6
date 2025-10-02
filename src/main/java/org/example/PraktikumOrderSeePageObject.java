package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PraktikumOrderSeePageObject {
    public WebDriver driver;
    public PraktikumOrderSeePageObject(WebDriver driver) {
        PageFactory.initElements(driver, this);
        this.driver = driver; }


    /**
     * посмотреть статус заказа
     */
    @FindBy(xpath = "//*[contains(@class, 'Button_Button__ra12g Button_Middle__1CSJM')]/..")
    private WebElement statusBtn;


    /**
     * метод для осуществления нажатия кнопки верх.заказать
     */
    public void clickstatusBtn() {
        statusBtn.click(); }


}
