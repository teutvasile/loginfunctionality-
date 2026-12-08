package Page;

import lombok.Getter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

@Getter
public class HomePage extends AbstractPage{

    @FindBy(xpath = "//h6[text()='Dashboard']")
    private WebElement dashboardSign;

    @FindBy(xpath = "//img[@alt='profile picture']")
    private WebElement userMeniu;

    @FindBy(xpath = "//a[text()='Logout']")
    private WebElement logOutButton;

    @FindBy(xpath = "//span[text()='Admin']")
    private WebElement AdminButton;

    @FindBy(xpath = "//label[text()='Username']")
    private WebElement Userfield;

    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[1]/div/div[2]/input")
    private WebElement numefield;

    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[2]/button[2]")
    private WebElement SearchButton;

    public HomePage(WebDriver driver) {
        super(driver);
    }
    public WebElement numefield() {
        return numefield;
    }
}
