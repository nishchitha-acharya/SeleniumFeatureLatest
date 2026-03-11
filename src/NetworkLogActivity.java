import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
//import org.openqa.selenium.devtools.v131.fetch.model.AuthChallengeResponse.Response;
//import org.openqa.selenium.devtools.v129.fetch.model.AuthChallengeResponse.Response;
import org.openqa.selenium.devtools.v131.network.Network;
import org.openqa.selenium.devtools.v131.network.model.AuthChallengeResponse.Response;
import org.openqa.selenium.devtools.v131.network.model.Request;

public class NetworkLogActivity {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeDriver driver = new ChromeDriver();
		DevTools devTools = driver.getDevTools();
		devTools.createSession();
		devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty()));
		
		
	/*	devTools.addListener(Network.requestWillBeSent(), request ->
		{
			Request req= request.getRequest();
			System.out.println(req.getUrl());
			//System.out.println(req.getHeaders());
			//req.getHeaders();
		}
				
				
				);
	*/
		devTools.addListener(Network.responseReceived(),response-> 
		{
			org.openqa.selenium.devtools.v131.network.model.Response res = response.getResponse();
		//	System.out.println(res.getUrl());
			//System.out.println(res.getStatus());
			
		
		//response.getResponse().getStatus();
			if(res.getStatus().toString().startsWith("4"))
			{
				System.out.println(res.getUrl());
			}
		});
		//driver.get("https://rahulshettyacademy.com/angularAppdemo/");
		//driver.findElement(By.xpath("//button[text()=' Virtual Library ']")).click();
		driver.get("https://meetingtest.sandbox-engagedly.com/");
		driver.findElement(By.name("user[user_name]")).sendKeys("nischithaacharya123@gmail.com");
		driver.findElement(By.name("user[password]")).sendKeys("Welcome@123");
		driver.findElement(By.className("signin-btn")).click();
		
		
	}

}
