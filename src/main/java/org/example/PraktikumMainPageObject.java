package org.example;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PraktikumMainPageObject {

    public WebDriver driver;
    public PraktikumMainPageObject(WebDriver driver) {
        PageFactory.initElements(driver, this);
        this.driver = driver; }

    /**
     * определение локатора кнопки Заказать вверхняя
     */
    @FindBy(xpath = "//*[contains(class(), 'Button_Button__ra12g')]/..")
    private WebElement orderBtn;

    /**
     * определение локатора кнопки Заказать нижняя
     */
    @FindBy(xpath = "//*[contains(class(), 'Button_Button__ra12g Button_Middle__1CSJM')]/..")
    private WebElement orderBtn2;


    /**
     * определение локатора раздела «Вопросы о важном»
     */
    @FindBy(xpath = "//*[contains(class(), 'Home_FAQ__3uVm4')]/..")
    private WebElement homeFAQ;
    /**
     * определение локатора поля Сколько это стоит? И как оплатить?
     */
    @FindBy(xpath = "//*[contains(class(), 'accordion__heading-0')]")
    private WebElement heading0;
    /**
     * определение локатора поля Хочу сразу несколько самокатов! Так можно?
     */
    @FindBy(xpath = "//*[contains(class(), 'accordion__heading-1')]")
    private WebElement heading1;
    /**
     * определение локатора поля Как рассчитывается время аренды?
     */
    @FindBy(xpath = "//*[contains(class(), 'accordion__heading-2')]")
    private WebElement heading2;
    /**
     * определение локатора поля Можно ли заказать самокат прямо на сегодня?
     */
    @FindBy(xpath = "//*[contains(class(), 'accordion__heading-3')]")
    private WebElement heading3;
    /**
     * определение локатора поля Можно ли продлить заказ или вернуть самокат раньше?
     */
    @FindBy(xpath = "//*[contains(class(), 'accordion__heading-4')]")
    private WebElement heading4;
    /**
     * определение локатора поля Можно ли отменить заказ?
     */
    @FindBy(xpath = "//*[contains(class(), 'accordion__heading-6')]")
    private WebElement heading6;
    /**
     * определение локатора поля Вы привозите зарядку вместе с самокатом?
     */
    @FindBy(xpath = "//*[contains(class(), 'accordion__heading-5')]")
    private WebElement heading5;
    /**
     * определение локатора поля Я жизу за МКАДом, привезёте?
     */
    @FindBy(xpath = "//*[contains(class(), 'accordion__heading-7')]")
    private WebElement heading7;



    /**
     * метод для осуществления нажатия кнопки Заказать вверхняя
     */
    public void clickOrderBtn() {
        orderBtn.click(); }
    /**
     * метод для осуществления нажатия кнопки Заказать нижняя
     */
    public void clickOrderBtn2() {
        orderBtn2.click(); }

    /**
     * метод  для осуществления нажатия кнопки Сколько это стоит? И как оплатить? раздела «Вопросы о важном»
     */
    public void clickHeading0() {
        heading0.click(); }
    /**
     * метод для осуществления нажатия кнопки Хочу сразу несколько самокатов! Так можно? раздела «Вопросы о важном»
     */
    public void clickHeading1() {
        heading1.click(); }
    /**
     * метод для осуществления нажатия кнопки Хочу сразу несколько самокатов! Так можно? раздела «Вопросы о важном»
     */
    public void clickHeading2() {
        heading2.click(); }
    /**
     * метод для осуществления нажатия кнопки Можно ли заказать самокат прямо на сегодня? раздела «Вопросы о важном»
     */
    public void clickHeading3() {
        heading3.click(); }
    /**
     * метод для осуществления нажатия кнопки Можно ли продлить заказ или вернуть самокат раньше? раздела «Вопросы о важном»
     */
    public void clickHeading4() {
        heading4.click(); }
    /**
     * метод для осуществления нажатия кнопки Вы привозите зарядку вместе с самокатом? раздела «Вопросы о важном»
     */
    public void clickHeading5() {
        heading5.click(); }
    /**
     * метод для осуществления нажатия кнопки Можно ли отменить заказ? раздела «Вопросы о важном»
     */
    public void clickHeading6() {
        heading6.click(); }
    /**
     * метод для осуществления нажатия кнопки Я жизу за МКАДом, привезёте? раздела «Вопросы о важном»
     */
    public void clickHeading7() {
        heading7.click(); }

}
