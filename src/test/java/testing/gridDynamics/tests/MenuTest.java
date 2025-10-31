package testing.gridDynamics.tests;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.Test;
import testing.gridDynamics.pages.MainPage;
import testing.gridDynamics.utils.SeleniumHelper;

import java.io.IOException;

public class MenuTest extends BaseTest {

    @Test
    public void SearchTest() throws InterruptedException, IOException {
        ExtentTest test = extentReports.createTest("Search test");
        String text = "AI";
        MainPage mainPage = new MainPage(driver);
        mainPage.clickCookiesBtn();
        test.log(Status.PASS,"Clicking Accept cookies", SeleniumHelper.getScreenshot(driver));
        mainPage.typeInSearch(text);
        test.log(Status.PASS,"Typing in Search Input", SeleniumHelper.getScreenshot(driver));
        String expected = "Results for \"AI\"";
        String actual = mainPage.getSearchResultHeader();
        Assert.assertEquals(actual,expected, "Header text has not invoked");
        test.log(Status.PASS,"Assertion passed", SeleniumHelper.getScreenshot(driver));
    }

    @Test
    public void ServicesMenuTest() throws InterruptedException {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickCookiesBtn();
        mainPage.hoverOverServicesMenu();
        Assert.assertTrue(mainPage.isServicesSubmenuDisplayed(), "Services submenu did not show up");
    }

    @Test
    public void IndustriesMenuTest() throws InterruptedException {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickCookiesBtn();
        mainPage.hoverOverIndustriesMenu();
        Assert.assertTrue(mainPage.isIndustriesSubmenuDisplayed(), "Industries submenu did not show up");
    }

    @Test
    public void InsightsMenuTest() throws InterruptedException {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickCookiesBtn();
        mainPage.hoverOverInsightsMenu();
        Assert.assertTrue(mainPage.isInsightsMenuDisplayed(), "Insights submenu did not show up");
    }
}
