package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;


import java.util.List;

public class SearchPage extends BasePage{
    private final By searchInput = By.className("pg-search-input");
    private final By searchBtn = By.className("pg-search-btn");
    private final By productNames = By.className("text-ellipsis-2");

    public SearchPage(WebDriver driver) {
        super(driver);
    }
    public void search(String keyword){
        type(searchInput,keyword);
        click(searchBtn);
        wait.until(ExpectedConditions.urlContains("search=" + keyword));
    }

    public List<WebElement> getProducts(){
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productNames));
    }
}