package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.commons.lang3.RandomStringUtils;
import java.time.Duration;

public class AddCustomer extends BasePage {

    private WebDriverWait wait;

    public AddCustomer(WebDriver driver) {
        super(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By doneSelection = By.xpath("//label[text()='Done']");
    private By firstNameInput = By.id("fname");
    private By lastNameInput = By.id("lname");
    private By emailInput = By.id("email");
    private By addressInput = By.name("addr");
    private By phoneInput = By.id("telephoneno");
    private By submitButton = By.name("submit");
    private By customerIDText = By.xpath("//td[@align='center']/h3");

    public String customerID;

    public void addNewCustomer() {
        long timestamp = System.currentTimeMillis();

        String firstName = "TestFN" + RandomStringUtils.randomAlphabetic(5);
        String lastName  = "TestLN" + RandomStringUtils.randomAlphabetic(5);
        String email = "user" + timestamp + "@mail.com";
        String phone = "010" + (timestamp % 10000000);

        wait.until(ExpectedConditions.elementToBeClickable(doneSelection)).click();
        driver.findElement(firstNameInput).sendKeys(firstName);
        driver.findElement(lastNameInput).sendKeys(lastName);
        driver.findElement(emailInput).sendKeys(email);

        WebElement addressField = driver.findElement(addressInput);
        Actions actions = new Actions(driver);
        actions.moveToElement(addressField).click().sendKeys("53St Cairo Egypt").perform();

        driver.findElement(phoneInput).sendKeys(phone);


        driver.findElement(submitButton).click();
    }

    public String getCustomerID() {
        customerID = wait.until(ExpectedConditions.visibilityOfElementLocated(customerIDText)).getText();
        System.out.println("Customer ID: " + customerID);
        return customerID;
    }
}
