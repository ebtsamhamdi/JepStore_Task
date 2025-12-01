package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddTariffPlanToCustomer extends BasePage {

    private WebDriverWait wait;

    public AddTariffPlanToCustomer(WebDriver driver) {
        super(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By customerNumInput = By.id("customer_id");
    private By planButton = By.id("sele");
    private By submitButton = By.name("submit");
    private By tariffPlanMessage = By.xpath("//h2[@style='font-weight:700;font-size:26px;line-height:39px;']");

    public void selectTariffPlan(String customerID) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(customerNumInput)).sendKeys(customerID);
        wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();

        WebElement Plan = driver.findElement(planButton);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior:'smooth', block:'center'});", Plan);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", Plan);
        //wait.until(ExpectedConditions.elementToBeClickable(planButton)).click();

        wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();

    }

    public String getTariffPlanMessage() {
        String message = wait.until(ExpectedConditions.visibilityOfElementLocated(tariffPlanMessage)).getText();
        System.out.println("Tariff Plan Message: " + message);
        return message;
    }
}
