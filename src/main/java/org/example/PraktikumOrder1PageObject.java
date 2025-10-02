package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PraktikumOrder1PageObject {
    public WebDriver driver;
    public PraktikumOrder1PageObject(WebDriver driver) {
        PageFactory.initElements(driver, this);
        this.driver = driver; }


    /**
     * определение локатора поля имя
     */
    @FindBy(xpath = "//*[contains(@placeholder, '* Имя')]/..")
    private WebElement nameField;
    /**
     * определение локатора поля фамилия
     */
    @FindBy(xpath = "//*[contains(@placeholder, '* Фамилия')]/..")
    private WebElement surnameField;
    /**
     * определение локатора поля адрес
     */
    @FindBy(xpath = "//*[contains(@placeholder, '* Адрес: куда привезти заказ')]/..")
    private WebElement addressField;
    /**
     * определение локатора поля метро
     */
    @FindBy(xpath = "//*[contains(@placeholder, '* Станция метро')]/..")
    private WebElement metroField;
    /**
     * определение локатора поля метро Черкизовская
     */
    @FindBy(xpath = "//*[contains(@value, 'Черкизовская')]/..")
    private WebElement metroCherkizovskayaField;
    /**
     * определение локатора поля телефон
     */
    @FindBy(xpath = "//*[contains(@placeholder, '* Телефон: на него позвонит курьер')]/..")
    private WebElement telephoneField;
    /**
     * определение локатора кнопки далее
     */
    @FindBy(xpath = "//*[contains(text(), 'Далее')]/..")
    private WebElement furtherBtn;


    /**
     * метод для ввода имя
     */
    public void inputNameField(String name) {
        nameField.sendKeys(name); }
    /**
     * метод для ввода фамилия
     */
    public void inputSurnameField(String surname) {
        surnameField.sendKeys(surname); }
    /**
     * метод для ввода адрес
     */
    public void inputAddressField(String address) {
        addressField.sendKeys(address); }
    /**
     * метод для ввода метро
     */
    public void inputMetroField(String metro) {
        metroField.sendKeys(metro); }
    /**
     * метод для ввода метро
     */
    public void inputTelephoneField(String telephone) {
        telephoneField.sendKeys(telephone); }
    /**
     * метод для осуществления нажатия кнопки далее
     */
    public void clickFurtherBtn() {
        furtherBtn.click(); }


}
