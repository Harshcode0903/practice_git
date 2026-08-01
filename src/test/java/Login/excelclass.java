package Login;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import genericUtility.excelUtility;
import genericUtility.fileUtility;

public class excelclass {

	public static void main(String[] args) throws IOException {
		WebDriver driver= null;
		fileUtility fu=new fileUtility();
		excelUtility ex=new excelUtility();
		String browser = fu.getDataFromPropertyFile("browser");

		if(browser.equals("chrome")) {
			driver=new ChromeDriver();
		}else if (browser.equals("firefox")) {
			driver=new FirefoxDriver();
		}else if (browser.equals("edge")) {
			driver=new EdgeDriver();
		}else {
			driver=new ChromeDriver();
		}
		
		String print = ex.getStringCellValueExcelFile("Sheet1", 1, 1);
		System.out.println(print);
		
		ex.writedataInExcelFile("Sheet1", 0, 6, "harsh");

	}

}
