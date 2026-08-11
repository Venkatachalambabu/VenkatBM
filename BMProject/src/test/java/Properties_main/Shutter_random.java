package Properties_main;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;
import java.util.Random;

public class Shutter_random {
	public static void Slat_random_modify() throws IOException {
		 String filePath = "src//main//resources//option and shutter.properties";

	        Properties props=new Properties();
	        FileInputStream in= new FileInputStream(filePath);
	        props.load(in);
	        in.close();
	        
	        Properties updateProps=new Properties();
	        Random random =new Random();
	        
	    
	        
	        for(String key : props.stringPropertyNames()) {
	        	String lowerkey=key.toLowerCase();
	        	String originValue=props.getProperty(key);
	        	String newvalue=originValue;
	        	if(lowerkey.contains("optioncode")) {
	        		newvalue = "code" + randomAlphaNum(random, 2) + (100 + random.nextInt(900));
	        	} else if (lowerkey.contains("fabricname")) {
	        		newvalue = "Shutter " + randomAlphaNum(random, 2) + (100 + random.nextInt(900));
	        	} else if (lowerkey.contains("colourname")) {
	        		newvalue = "Shutter colour " + randomAlphaNum(random, 2) + (100 + random.nextInt(900));
	        	} else if (lowerkey.contains("Suboption")) {
	        		newvalue = "Shutter Sub Option " + randomAlphaNum(random, 2) + (100 + random.nextInt(900));
	        	} else if (lowerkey.contains("supplier")) {
	        		newvalue = "Supplier " + randomAlphaNum(random, 2) + (100 + random.nextInt(900));
	        	} else if (lowerkey.contains("Suboptioncode")) {
	        		newvalue = "Scode " + randomAlphaNum(random, 2) + (100 + random.nextInt(900));
	        	} else if (lowerkey.contains("singleoptionname")) {
	        		newvalue = "Shutter Single Option " + randomAlphaNum(random, 2) + (100 + random.nextInt(900));
	        	} else if (lowerkey.contains("optionname")) {
	        		newvalue = "Shutter Multi Option " + randomAlphaNum(random, 2) + (100 + random.nextInt(900));
	        	} else if (lowerkey.contains("fabriccode")) {
	        		newvalue = "Shutter Code " + randomAlphaNum(random, 2) + (100 + random.nextInt(900));
	        	} else if (lowerkey.contains("addpricegroup")) {
	        		newvalue = "Shutter Blind Price " + randomAlphaNum(random, 2) + (100 + random.nextInt(900));
	        	} else if (lowerkey.contains("soptioncode")) {
	        		newvalue = "Scode " + randomAlphaNum(random, 2) + (100 + random.nextInt(900));
	        	} else if (lowerkey.contains("colourcode")) {
	        		newvalue = "Shutter Colour " + randomAlphaNum(random, 2) + (100 + random.nextInt(900));
	        	} else if (lowerkey.contains("optionnameT")) {
	        		newvalue = "Shutter Multi OptionT " + randomAlphaNum(random, 2) + (100 + random.nextInt(900));
	        	} else if (lowerkey.contains("soptionnameT")) {
	        		newvalue = "Slat Single OptionT " + randomAlphaNum(random, 2) + (100 + random.nextInt(900));
	        	} else if (lowerkey.contains("location")) {
	        		newvalue = "Shutter Location " + randomAlphaNum(random, 2) + (100 + random.nextInt(900));
	        	} else if (lowerkey.contains("suboptionshutter")) {
	        		newvalue = "Shutter Suboption " + randomAlphaNum(random, 2) + (100 + random.nextInt(900));
	        	}
	        	updateProps.setProperty(key, newvalue);
	        	
	        }
	        
	        String todayDate = new SimpleDateFormat("dd-MM-yyyy").format(new Date());
	        String comment = "Partially Randomized Properties - " + todayDate;
	        	FileOutputStream out=new FileOutputStream(filePath);
	        	updateProps.store(out, "partially Randomized properties");
	        out.close();
	        System.out.println("✅ Selected keys randomized successfully.");

		}
	    private static String randomAlphaNum(Random random, int length) {
	        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
	        StringBuilder sb = new StringBuilder();
	        for (int i = 0; i < length; i++) {
	            sb.append(chars.charAt(random.nextInt(chars.length())));
	        }
	        return sb.toString();
	    }
	
}
