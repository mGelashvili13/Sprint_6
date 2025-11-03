package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PraktikumOrderYesOrNoPageObject {
    public WebDriver driver;
    public PraktikumOrderYesOrNoPageObject(WebDriver driver) {
        PageFactory.initElements(driver, this);
        this.driver = driver; }


    /**
     * нет
     */
    @FindBy(xpath = "//*[contains(@class, 'Button_Button__ra12g Button_Middle__1CSJM Button_Inverted__3IF-i')]/..")
    private WebElement noBtn;
    /**
     * да
     */
    @FindBy(xpath = "//*[contains(@class, 'Button_Button__ra12g Button_Middle__1CSJM')]/..")
    private WebElement yesBtn;

    /**
     * метод для осуществления нажатия кнопки верх.заказать
     */
    public void clickNoBtn() {
        noBtn.click(); }
    /**
     * метод для осуществления нажатия кнопки нижн.заказать
     */
    public void clickYesBtn() {
        yesBtn.click(); }

}
