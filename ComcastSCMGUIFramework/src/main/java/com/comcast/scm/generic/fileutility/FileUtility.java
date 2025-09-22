package com.comcast.scm.generic.fileutility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
	
	public String getDataFromPropertiesFile(String key) throws IOException
	{
		FileInputStream fis = new FileInputStream("C:\\Users\\DELL\\git\\repository5\\ComcastSCMGUIFramework\\src\\main\\resources\\CommonData.properties");
		Properties pObj = new Properties();
		pObj.load(fis);
		String data = pObj.getProperty(key);		
		return data;
	}
	
	public void writeDataIntoPropertyFile(String key, String value) throws IOException
	{
		
		Properties props = new Properties();
		
		try {
			
			FileInputStream in = new FileInputStream("C:\\Users\\DELL\\git\\repository5\\ComcastSCMGUIFramework\\src\\main\\resources\\CommonData.properties");
			props.load(in);
			in.close();
			
			props.setProperty(key, value);
			
			FileOutputStream fos = new FileOutputStream("C:\\Users\\DELL\\git\\repository5\\ComcastSCMGUIFramework\\src\\main\\resources\\CommonData.properties");
			props.store(fos, value);
			fos.close();
			
			System.out.println("Property written: " + key + "=" +value);
			
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
		
		
	}
}
