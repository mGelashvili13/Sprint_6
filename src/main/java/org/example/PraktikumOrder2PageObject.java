package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PraktikumOrder2PageObject {
    public WebDriver driver;
    public PraktikumOrder2PageObject(WebDriver driver) {
        PageFactory.initElements(driver, this);
        this.driver = driver; }

    /**
     * определение локатора поля когда привезти
     */
    @FindBy(xpath = "//*[contains(@placeholder, '* Когда привезти самокат')]/..")
    private WebElement whenTimeField;
    /**
     * определение локатора поля когда привезти 04.10.25
     */
    @FindBy(xpath = "//*[contains(@class, 'react-datepicker__day react-datepicker__day--004 react-datepicker__day--selected react-datepicker__day--weekend')]/..")
    private WebElement whenTime041025Field;
    /**
     * определение локатора поля срок аренды
     */
    @FindBy(xpath = "//*[contains(@text(), '* Срок аренды')]/..")
    private WebElement leasePeriodField;

    /**
     * определение локатора поля срок аренды Dropdown
     */
    @FindBy(xpath = "//*[contains(@class, 'Dropdown-arrow')]/..")
    private WebElement leasePeriodDropdown;
    /**
     * определение локатора поля срок аренды 2 суток
     */
    @FindBy(xpath = "//*[contains(@text(), 'двое суток')]/..")
    private WebElement twoDaysField;
    /**
     * определение локатора поля Цвет самоката
     */
    @FindBy(xpath = "//*[contains(@text(), 'Цвет самоката')]/..")
    private WebElement scooterColorField;

    /**
     * определение локатора поля чёрный жемчуг
     */
    @FindBy(xpath = "//*[contains(@text(), 'чёрный жемчуг')]/..")
    private WebElement blackPearlField;

    /**
     * определение локатора поля Комментарий для курьера
     */
    @FindBy(xpath = "//*[contains(@placeholder, 'Комментарий для курьера')]/..")
    private WebElement commentField;
    /**
     * определение локатора кнопки заказать вверху
     */
    @FindBy(xpath = "//*[contains(@class, 'Button_Button__ra12g')]/..")
    private WebElement upPegOrderBtn;
    /**
     * определение локатора кнопки заказать внизу
     */
    @FindBy(xpath = "//*[contains(@class, 'Button_Button__ra12g Button_Middle__1CSJM')]/..")
    private WebElement downPegOrderBtn;



    /**
     * метод для осуществления нажатия кнопки когда привезти
     */
    public void clickWhenTimeField() {
        whenTimeField.click(); }
    /**
     * метод для ввода когда привезти whenTime041025Field
     */
    public void clickTime041025Field() {
        whenTime041025Field.click(); }


    /**
     * метод для осуществления нажатия кнопки срок аренды
     */
    public void clickleasePeriodField() {
        leasePeriodField.click(); }
    /**
     * метод для ввода 2суток
     */
    public void clicktwoDaysField() {
        twoDaysField.click(); }


    /**
     * метод для осуществления выбора цвета
     */
    public void clickscooterColorField() {
        scooterColorField.click(); }
    /**
     * метод для осуществления выбора цвета черный
     */
    public void clickblackPearlField() {
        blackPearlField.click(); }


    /**
     * метод для ввода комментария
     */
    public void inputcommentField(String name) {
        commentField.sendKeys(name); }

    /**
     * метод для осуществления нажатия кнопки верх.заказать
     */
    public void clickUpPegOrderBtn() {
        upPegOrderBtn.click(); }
    /**
     * метод для осуществления нажатия кнопки нижн.заказать
     */
    public void clickDownPegOrderBtn() {
        downPegOrderBtn.click(); }

}
