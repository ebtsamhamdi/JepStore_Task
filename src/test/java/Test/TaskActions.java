package Test;

import Pages.AddCustomer;
import Pages.AddTariffPlanToCustomer;
import Pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TaskActions extends BaseTest{
    HomePage homePage;
    AddCustomer addCustomer;
    AddTariffPlanToCustomer addTariffPlanToCustomer;
    String createdCustomerId;

    @Test
    public void AddCustomer() throws InterruptedException {
        homePage = new HomePage(driver);
        addCustomer = new AddCustomer(driver);


        homePage.openCustomerPage();
        addCustomer.addNewCustomer();
        createdCustomerId = addCustomer.getCustomerID();
    }

    @Test(dependsOnMethods = "AddCustomer")
    public void AddTariffCustomer() throws InterruptedException {
        homePage = new HomePage(driver);
        addCustomer = new AddCustomer(driver);
        addTariffPlanToCustomer = new AddTariffPlanToCustomer(driver);


        homePage.openTariffPlanCustomerPage();
        addTariffPlanToCustomer.selectTariffPlan(createdCustomerId);


        String Actual = addTariffPlanToCustomer.getTariffPlanMessage();
        String expected = "Congratulation Tariff Plan assigned";
        Assert.assertEquals(Actual,expected);
    }
}
