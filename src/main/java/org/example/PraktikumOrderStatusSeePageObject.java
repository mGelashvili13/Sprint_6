package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PraktikumOrderStatusSeePageObject {
    public WebDriver driver;
    public PraktikumOrderStatusSeePageObject(WebDriver driver) {
        PageFactory.initElements(driver, this);
        this.driver = driver; }


    /**
     * посмотреть статус заказа имя
     */
    @FindBy(xpath = "//*[contains(@class, 'Track_Value__15eEX')]/..")
    private WebElement nameElement ;

    /**
     * посмотреть статус заказа фамилия
     */
    @FindBy(xpath = "//*[contains(@class, 'Track_Value__15eEX')]/..")
    private WebElement surnameElement ;
    /**
     * посмотреть статус заказа телефон
     */
    @FindBy(xpath = "//*[contains(@class, 'Track_Value__15eEX')]/..")
    private WebElement telephoneElement ;



    /**
     * метод для получения имени пользователя из меню пользователя
     */
    public String getUserName() {
        String userName = nameElement.getText();
        return userName; }
    /**
     * метод для получения имени пользователя из меню пользователя
     */
    public String getUserSurName() {
        String userSurName = surnameElement.getText();
        return userSurName; }
    /**
     * метод для получения имени пользователя из меню пользователя
     */
    public String getUserTelephone() {
        String usertelephone = telephoneElement.getText();
        return usertelephone; }


}
