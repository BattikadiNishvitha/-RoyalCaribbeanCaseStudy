package trial;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class RoyalCaribbeanCaseStudy {
	public static void openFilters(WebDriverWait wait) {
        WebElement allFilters = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//*[@id=\"filters-wrapper\"]/div/div[1]/button")));
        allFilters.click();
    }
 
    public static void clickApply(WebDriverWait wait) {
        WebElement applyBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        //By.xpath("//*[@id=\'filters_modal\']/div[2]/span[2]/button[2]")));
                		By.xpath("//button[@class='BasicButton_root__1q129h20 BasicButton_fullColor__1q129h21 base_button__1hlpncd2 base_trigger__1hlpncd1 Footer_button__p496ei5']")));
        applyBtn.click();
    }

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		//WebDriver driver=new EdgeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://www.royalcaribbean.com/alaska-cruises");
		driver.manage().window().maximize();
		
		// Check Search Option
		WebElement searchIcon=driver.findElement(By.xpath("//*[@id=\"global-nav-search-button\"]/a/img"));
		boolean status=searchIcon.isDisplayed();
		System.out.println("Display Status:"+status);
		
		searchIcon.click();
		 
		// Search for Rhapsody of the Seas
		WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"root\"]/div[1]/div/div/div/input")));
		searchBox.sendKeys("Rhapsody of the Seas");
		searchBox.sendKeys(Keys.ENTER);
		
		WebElement firstResult = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"root\"]/div[1]/div/div/div[3]/div[1]/a")));
		firstResult.click();
		
		// Click Book Now
        WebElement bookNow = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"basicTile-2006817060\"]/div/a/div[2]/p[5]/span/span")));
        bookNow.click();
        
        // Select Month 
        openFilters(wait);
        WebElement monthButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html[1]/body[1]/div[1]/div[3]/div[1]/div[1]/div[2]/div[2]/div[2]/div[1]/div[1]/menu[1]/li[1]/div[1]/*[name()='svg'][1]")));
        monthButton.click();
        List<WebElement> months = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//button[@data-testid='month-pill-button']")));
         
        int count = 0;
         
        for (WebElement month : months) {
         
            // Check if month is enabled
            if (month.isEnabled()) {
         
                ((JavascriptExecutor) driver)
                        .executeScript("arguments[0].scrollIntoView(true);", month);
         
                ((JavascriptExecutor) driver)
                        .executeScript("arguments[0].click();", month);
         
                count++;
         
                if (count == 4) {
                    break;
                }
            }
        }
         
        System.out.println("4 enabled months selected successfully");
        clickApply(wait);
        System.out.println("Apply button clicked successfully");
        
        // Select Departure Port
        openFilters(wait);
        //WebElement departureSection = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"filters_modal\"]/div[1]/div/menu/li[2]/div/span")));
        WebElement departureSection = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"filters_modal\"]/div[1]/div/menu/li[2]/div/span")));
        departureSection.click();
        
        //List<WebElement> ports = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[contains(@class,'FilterGroupList_group')]//button")));
        List<WebElement> ports = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("/html[1]/body[1]/div[1]/div[3]/div[1]/div[1]/div[2]/div[2]/div[2]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/button[2]")));
        for (WebElement port : ports) {
            if (port.isEnabled()) {
                port.click();
                break;
            }
        }
        clickApply(wait);
        System.out.println("Apply button clicked successfully");
        
        openFilters(wait);
        
        // Click Destination section header (if collapsible)
        WebElement destinationSection = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html[1]/body[1]/div[1]/div[3]/div[1]/div[1]/div[2]/div[2]/div[2]/div[1]/div[1]/menu[1]/li[3]/div[1]/*[name()='svg'][1]")));
      
        destinationSection.click();
      
        // Select first enabled destination
        List<WebElement> destinations = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("/html[1]/body[1]/div[1]/div[3]/div[1]/div[1]/div[2]/div[2]/div[2]/div[1]/div[1]/div[2]/div[1]/button[1]/span[1]")));
      
        for (WebElement destination : destinations) {
      
            if (destination.isEnabled()) {
                destination.click();
                break;
            }
        }
      
        System.out.println("Destination selected successfully");
      
        clickApply(wait);
        
        
        // Select Nights
        openFilters(wait);
        
        // Click Number of Nights section
        WebElement nightsSection = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html[1]/body[1]/div[1]/div[3]/div[1]/div[1]/div[2]/div[2]/div[2]/div[1]/div[1]/menu[1]/li[4]/div[1]/*[name()='svg'][1]")));
      
        nightsSection.click();
      
        // Select first enabled night option
        List<WebElement> nights = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("/html[1]/body[1]/div[1]/div[3]/div[1]/div[1]/div[2]/div[2]/div[2]/div[1]/div[1]/div[1]/div[1]/button[1]/span[1]")));
      
        for (WebElement night : nights) {
        
          if (night.isEnabled()) {
             night.click();
             break;
            }
        }
      
        System.out.println("Number of nights selected successfully");
      
        clickApply(wait);
        
     // Click Sort dropdown
        WebElement sortDropdown = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html[1]/body[1]/div[1]/div[3]/div[1]/div[1]/div[2]/div[3]/div[1]/div[1]/div[2]/div[1]/div[2]/div[1]/button[1]/p[1]")));
         
        sortDropdown.click();
         
        // Click Price Lowest to Highest option
        WebElement priceOption = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html[1]/body[1]/div[1]/div[3]/div[1]/div[1]/div[2]/div[3]/div[1]/div[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[1]/ul[1]/li[2]/p[1]")));
         
        priceOption.click();
         
        System.out.println("Sorted by Price: Lowest to Highest successfully");
         
        
        List<WebElement> cruiseResults = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.xpath("/html[1]/body[1]")));
         
        // Get total count
        int resultCount = cruiseResults.size();
         
        System.out.println("Total number of cruise search results: " + resultCount);
        
        driver.quit();


	}

}


