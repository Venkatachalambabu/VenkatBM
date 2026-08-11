package Properties_main;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;
import java.util.Random;

public class Blind_fabric_random {
	public static void Blindfabric_random_modify() throws IOException {
		String filePath = "src//main//resources//option and fabric.properties";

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
        		newvalue = "code" + randomAlphaNum(random, 1) + (100 + random.nextInt(900));
        	} else if (lowerkey.contains("fabricname")) {
        		newvalue = "BlindFabric " + randomAlphaNum(random, 1) + (100 + random.nextInt(900));
        	} else if (lowerkey.contains("colourname")) {
        		newvalue = "Blind colour " + randomAlphaNum(random, 1) + (100 + random.nextInt(900));
        	} else if (lowerkey.contains("Suboption")) {
        		newvalue = "Sub Option " + randomAlphaNum(random, 1) + (100 + random.nextInt(900));
        	} else if (lowerkey.contains("supplier")) {
        		newvalue = "Supplier " + randomAlphaNum(random, 1).toUpperCase() + (100 + random.nextInt(900));
        	} else if (lowerkey.contains("Suboptioncode")) {
        		newvalue = "Scode " + randomAlphaNum(random, 1) + (100 + random.nextInt(900));
        	} else if (lowerkey.contains("singleoptionname")) {
        		newvalue = "Single Option " + randomAlphaNum(random, 1) + (100 + random.nextInt(900));
        	} else if (lowerkey.contains("optionname")) {
        		newvalue = "Multi Option " + randomAlphaNum(random, 1) + (100 + random.nextInt(900));
        	} else if (lowerkey.contains("fabriccode")) {
        		newvalue = "Blind Code " + randomAlphaNum(random, 1) + (100 + random.nextInt(900));
        	} else if (lowerkey.contains("addpricegroup")) {
        		newvalue = "Blind Price " + randomAlphaNum(random, 1) + (100 + random.nextInt(900));
        	} else if (lowerkey.contains("soptioncode")) {
        		newvalue = "Scode " + randomAlphaNum(random, 1) + (100 + random.nextInt(900));
        	} else if (lowerkey.contains("colourcode")) {
        		newvalue = "Colour Code " + randomAlphaNum(random, 1) + (100 + random.nextInt(900));
        	} else if (lowerkey.contains("soptionnameT")) {
        		newvalue = "Single OptionT " + randomAlphaNum(random, 1) + (100 + random.nextInt(900));
        	} else if (lowerkey.contains("optionnameT")) {
        		newvalue = "Multi  OptionT " + randomAlphaNum(random, 1) + (100 + random.nextInt(900));
        	} else if (lowerkey.contains("location")) {
        		newvalue = "Blind Location " + randomAlphaNum(random, 1) + (100 + random.nextInt(900));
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
