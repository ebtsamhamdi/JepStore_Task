package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage extends BasePage {

    private WebDriverWait wait;

    public HomePage(WebDriver driver) {
        super(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By sideMenuButton = By.xpath("//a[@href='#menu' and span='Menu']");
    private By addCustomerLink = By.xpath("//nav[@id='menu']//a[@href='addcustomer.php']");
    private By addTariffPlanCustomerLink = By.xpath("//nav[@id='menu']//a[@href='assigntariffplantocustomer.php']");

    public void openCustomerPage() {
        wait.until(ExpectedConditions.elementToBeClickable(sideMenuButton)).click();
        wait.until(ExpectedConditions.elementToBeClickable(addCustomerLink)).click();
    }

    public void openTariffPlanCustomerPage() {
        wait.until(ExpectedConditions.elementToBeClickable(sideMenuButton)).click();
        wait.until(ExpectedConditions.elementToBeClickable(addTariffPlanCustomerLink)).click();
    }
}
