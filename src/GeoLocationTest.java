import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;

public class GeoLocationTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeDriver driver = new ChromeDriver();
		DevTools devTools = driver.getDevTools();
		devTools.createSession();
		
		Map<String, Object> deviceMetrics = new HashMap<String, Object>();
		deviceMetrics.put("latitude", 40);
		deviceMetrics.put("longitude", 3);
		deviceMetrics.put("accuracy", 1);
		
		driver.executeCdpCommand("Emulation.setGeolocationOverride",deviceMetrics );
		driver.get("https://google.com");
		
	//	driver.findElement(By.cssSelector(".LC20lb")).click();
		
		driver.findElement(By.name("q")).sendKeys("netflix",Keys.ENTER);
	//	System.out.println(driver.findElement(By.className(" default-ltr-cache-jmnaey euy28770")));

	}

}
