package Properties_main;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;
import java.util.Random;

public class TradePortal {
	
	public static Properties loadTradeUserProperties() throws IOException {
		String file = "src/main/resources/TradeUser.properties";
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(file);
		prop.load(fis);
		fis.close();
		return prop;
	}

    public static Properties TradeUser_random_modify() throws IOException {
        String filePath = "src/main/resources/TradeUser.properties";

        // Load existing properties
        Properties props = new Properties();
        FileInputStream in = new FileInputStream(filePath);
        props.load(in);
        in.close();

        // Properties to update
        Properties updateProps = new Properties();

        Random random = new Random();

        for (String key : props.stringPropertyNames()) {
            String lowerKey = key.toLowerCase();
            String newValue = props.getProperty(key);

            if (lowerKey.contains("loginid")) {
                newValue = "Testing" + (100 + random.nextInt(900));
            }
//            } else if (lowerKey.contains("password")) {
//                newValue = "Pass@" + (100 + random.nextInt(900));
//            } else if (lowerKey.contains("confirmpassword")) {
//                // Confirm password should match password
//                newValue = updateProps.getProperty("password");
//            }

            updateProps.setProperty(key, newValue);
        }

        // Save with timestamp
        String todayDate = new SimpleDateFormat("dd-MM-yyyy").format(new Date());
        FileOutputStream out = new FileOutputStream(filePath);
        updateProps.store(out, "Randomized TradeUser Properties - " + todayDate);
        out.close();
        
        return updateProps;
    }

    public static void main(String[] args) throws IOException {
        TradeUser_random_modify();
        ;
    }
}
