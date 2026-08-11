package Properties_main;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.Properties;
import java.util.Random;
import java.util.*;

public class Contact_random {
	 public static void Contact_random_modify() throws IOException {
	        // Path to your properties file
	        String filePath = "src//main//resources//Add_conatct2.properties";

	        Properties props = new Properties();
	        FileInputStream in = new FileInputStream(filePath);
	        props.load(in);
	        in.close();

	        Properties updateProps = new Properties();
	        Random random = new Random();

	        for (String key : props.stringPropertyNames()) {
	            String lowerkey = key.toLowerCase();
	            String originValue = props.getProperty(key);
	            String newvalue = originValue;

	            if (lowerkey.contains("firstname")) {
	                newvalue = "Automation" + randomAlphabet(random) + (100 + random.nextInt(900));
	            } else if (lowerkey.contains("address")) {
	                newvalue = "address " + (100 + random.nextInt(900));
	            } else if (lowerkey.contains("companyname")) {
	                newvalue = "Laraveltest " + randomAlphabet(random) + (100 + random.nextInt(900));
	            }  else if (lowerkey.contains("lastname")) {
	                newvalue = "Team " + randomAlphabet(random) + (100 + random.nextInt(900));
	            }else if (lowerkey.contains("accountref")) {
	                newvalue = "Account " + randomAlphaNum(random,2) + (100 + random.nextInt(900));
	            }
	            
	            updateProps.setProperty(key, newvalue);
	        }

	        String todayDate = new SimpleDateFormat("dd-MM-yyyy").format(new Date());
	        FileOutputStream out = new FileOutputStream(filePath);
	        updateProps.store(out, "Partially Randomized Properties - " + todayDate);
	        out.close();

	        System.out.println("✅ Selected keys in contact randomized successfully.");
	    }

	    // Helper method to generate a random alphabet character
	    private static String randomAlphabet(Random random) {
	        char randomChar = (char) ('A' + random.nextInt(26)); // A-Z
	        return String.valueOf(randomChar);
	    }
	    
	    private static String randomAlphaNum(Random random, int length) {
	        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
	        StringBuilder sb = new StringBuilder();
	        for (int i = 0; i < length; i++) {
	            sb.append(chars.charAt(random.nextInt(chars.length())));
	        }
	        return sb.toString();
	    }

	    public static void main(String[] args) throws IOException {
	        Contact_random_modify();
	    }
	
}
