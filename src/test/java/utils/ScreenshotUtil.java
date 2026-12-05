package utils;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;


public class ScreenshotUtil {

	public static String captureScreensot(String scenario) {
		
		try{File f= new File("Reports/Screenshots");
		if(!f.exists()) {
			f.mkdirs();
		}
		
		TakesScreenshot ts = (TakesScreenshot)DriverFactory.getDriver();
		File scrnshot= ts.getScreenshotAs(OutputType.FILE);
		String path="Reports/Screenshots/"+scenario+".png";
		
		Files.copy(scrnshot.toPath(),new File(path).toPath(),StandardCopyOption.REPLACE_EXISTING);
		return path;
		}catch(Exception e) {
			return "";
		}
	}
}
