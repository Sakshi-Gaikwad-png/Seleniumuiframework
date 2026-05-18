package com.demowebshop.generic_utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.xmlbeans.impl.xb.xsdschema.Public;

public class FileUtility {


	public final String filePath= "./src/test/resources/CommonDataLogin.properties";
	
	public String fetchDataFromPropertyFile(String keyName) throws IOException 
	{
		//Internally Crating File Class object and Converting
		FileInputStream fis = new FileInputStream(filePath);
		Properties prop = new Properties();
		prop.load(fis);
		fis.close();
		return prop.getProperty(keyName);		
	}
}
