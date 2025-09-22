package Automation;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

public class ForBrokenLinks {
	
	public static void brokenlinks(String str) {	
		
		try {
			HttpURLConnection httpurl = null;
			
			URL url = new URL(str);
			
			httpurl = (HttpURLConnection) url.openConnection();
			
			httpurl.connect();
			
			int statuscode = httpurl.getResponseCode();
			
			if(statuscode >= 400) {
				
				System.out.println("Invalid broken links" + str);		
			}
			else {
				
				System.out.println("Given link is valid" + str);
			}
		} catch (MalformedURLException e) {
			
			e.printStackTrace();
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		
		
		
	}

}
