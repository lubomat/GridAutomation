package testing.gridDynamics.pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import testing.gridDynamics.utils.SeleniumHelper;

import java.time.Duration;
import java.util.List;

public class MainPage {

    @FindBy(id = "onetrust-accept-btn-handler")
    private WebElement cookiesAccBtn;
//    private By cookiesAccBtnBy = By.id("onetrust-accept-btn-handler");

    @FindBy(css = "button.menu-item.search")
    private WebElement searchButton;
    @FindBy(name = "_sf_s")
    private WebElement searchInput;
    @FindBy(css = "h2._blockHeader_1swpo_1")
    private WebElement searchResultHeader;

    @FindBy(linkText = "Services")
    private WebElement menuServices;
    @FindBy(linkText = "Artificial intelligence")
    private WebElement artificialIntelligenceLink;
    @FindBy(linkText = "Digital engagement")
    private WebElement digitalEngagementLink;

    @FindBy(linkText = "Industries")
    private WebElement menuIndustries;
    @FindBy(linkText = "Retail")
    private WebElement retailLink;
    @FindBy(linkText = "Manufacturing and CPG")
    private WebElement manufacturingAndCPGLink;


    @FindBy(linkText = "Insights")
    private WebElement menuInsights;
    @FindBy(linkText = "Articles")
    private WebElement articlesLink;
    @FindBy(linkText = "Ebooks")
    private WebElement ebooksLink;


    private SeleniumHelper helper;
    private WebDriver driver;
    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.helper = new SeleniumHelper(driver);
        PageFactory.initElements(driver, this);
    }

    public void clickCookiesBtn() throws InterruptedException {
//        helper.waitForClickable(cookiesAccBtn,Duration.ofSeconds(5)).click();
        Thread.sleep(2000);
        cookiesAccBtn.click();
    }

    public void typeInSearch(String text) {
        searchButton.click();
        searchInput.sendKeys(text);
        searchInput.sendKeys(Keys.ENTER);

    }
    public String getSearchResultHeader() {
        helper.waitForVisible(searchResultHeader,Duration.ofSeconds(5));
        return searchResultHeader.getText();
    }


    public void hoverOverServicesMenu() {
        Actions actions = new Actions(driver);
        actions.moveToElement(menuServices).perform();
    }
    public boolean isServicesSubmenuDisplayed() {
        return List.of(artificialIntelligenceLink, digitalEngagementLink)
                .stream()
                .allMatch(link -> {
                    helper.waitForVisible(link, Duration.ofSeconds(4));
                    return link.isDisplayed();
                });
    }

    public void hoverOverIndustriesMenu() {
        Actions actions = new Actions(driver);
        actions.moveToElement(menuIndustries).perform();
    }
    public boolean isIndustriesSubmenuDisplayed() {
        return List.of(retailLink, manufacturingAndCPGLink)
                .stream()
                .allMatch(link -> {
                    helper.waitForVisible(link,Duration.ofSeconds(4));
                    return link.isDisplayed();
                });
    }

    public void hoverOverInsightsMenu() {
        Actions actions = new Actions(driver);
        actions.moveToElement(menuInsights).perform();
    }
    public boolean isInsightsMenuDisplayed() {
        return List.of(articlesLink, ebooksLink)
                .stream()
                .allMatch(link -> {
                    helper.waitForVisible(link,Duration.ofSeconds(4));
                    return link.isDisplayed();
                });
    }
}