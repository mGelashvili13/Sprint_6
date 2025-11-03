import org.example.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ChromeTest {
    private WebDriver driver;

    @Test
    public void praktikumMainPageObjectTest() {
        // Создаём драйвер для браузера Chrome
        ChromeDriver driver = new ChromeDriver();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--headless", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        // Открой нужную страницу
        driver.get(ConfProperties.readProperty("loginpage"));

        // создать объект класса страницы главной
        PraktikumMainPageObject praktikumMainPageObject = new PraktikumMainPageObject(driver);
        // выполнить действия
        praktikumMainPageObject.clickOrderBtn2();
        // вводим данные в форму заказа
        PraktikumOrder1PageObject praktikumOrder1PageObject = new PraktikumOrder1PageObject(driver);
        praktikumOrder1PageObject.inputNameField(ConfProperties.readProperty("inputNameField"));
        praktikumOrder1PageObject.inputSurnameField(ConfProperties.readProperty("inputSurnameField"));
        praktikumOrder1PageObject.inputAddressField(ConfProperties.readProperty("inputAddressField"));
        praktikumOrder1PageObject.inputMetroField(ConfProperties.readProperty("inputMetroField"));
        praktikumOrder1PageObject.inputTelephoneField(ConfProperties.readProperty("inputTelephoneField"));
        praktikumOrder1PageObject.clickFurtherBtn();
        // вводим данные вторая страница в форму заказа
        PraktikumOrder2PageObject praktikumOrder2PageObject = new PraktikumOrder2PageObject(driver);
        praktikumOrder2PageObject.clickWhenTimeField();
        praktikumOrder2PageObject.clickTime041025Field();
        praktikumOrder2PageObject.clickblackPearlField();
        praktikumOrder2PageObject.clicktwoDaysField();
        praktikumOrder2PageObject.clickscooterColorField();
        praktikumOrder2PageObject.clickblackPearlField();
        praktikumOrder2PageObject.inputcommentField(ConfProperties.readProperty("inputcommentField"));
        praktikumOrder2PageObject.clickUpPegOrderBtn();
        //оформили заказ
        PraktikumOrderYesOrNoPageObject praktikumOrderYesOrNoPageObject = new PraktikumOrderYesOrNoPageObject(driver);
        praktikumOrderYesOrNoPageObject.clickYesBtn();
        //посмотреть статус заказа
        PraktikumOrderSeePageObject praktikumOrderSeePageObject = new PraktikumOrderSeePageObject(driver);
        praktikumOrderSeePageObject.clickstatusBtn();
        //сверить данные созданного заказа и из файла
        PraktikumOrderStatusSeePageObject praktikumOrderStatusSeePageObject = new PraktikumOrderStatusSeePageObject(driver);
        //получаем отображаемый элемент
        String userName = praktikumOrderStatusSeePageObject.getUserName();
        //и сравниваем его с названием из файла настроек

        assertEquals(ConfProperties.readProperty("inputNameField"), userName);

        //получаем отображаемый элемент
        String user = praktikumOrderStatusSeePageObject.getUserSurName();
        //и сравниваем его с названием из файла настроек
       assertEquals(ConfProperties.readProperty("inputSurnameField"), user);

        //получаем отображаемый элемент
        String userTelephone = praktikumOrderStatusSeePageObject.getUserTelephone();
        //и сравниваем его с названием из файла настроек
      assertEquals(ConfProperties.readProperty("inputTelephoneField"), userTelephone);
    }


    @AfterEach
    public void teardown() {
        // Закрой браузер
        driver.quit();
    }
}
