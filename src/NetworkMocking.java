import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v130.fetch.Fetch;

public class NetworkMocking {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		DevTools devTools = driver.getDevTools();
		devTools.createSession();
	 devTools.send(Fetch.enable(Optional.empty(), Optional.empty()));
	 devTools.addListener(Fetch.requestPaused(), request->
	 {
		 if(request.getRequest().getUrl().contains("shetty"))
		 {
		   String   mockedUl = request.getRequest().getUrl().replace("=shetty", "=BadGuy");
			 System.out.println(mockedUl);
	      devTools.send(Fetch.continueRequest(request.getRequestId(), Optional.of(mockedUl), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));
		
		 }
		 else
		 {
			 devTools.send(Fetch.continueRequest(request.getRequestId(), Optional.of(request.getRequest().getUrl()), Optional.empty(), Optional.empty(),
					 Optional.empty(), Optional.empty()));
			 
		 }
	 });

	 driver.get("https://rahulshettyacademy.com/angularAppdemo/");
     driver.findElement(By.xpath("//button[text()=' Virtual Library ']")).click();
     System.out.println(System.currentTimeMillis());
	}

}
