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

public class Productname_random {
	public static void Productname_random_modify() throws IOException {
        // Path to your properties file
        String filePath = "src//main//resources//Productname.properties";

        Properties props=new Properties();
        FileInputStream in= new FileInputStream(filePath);
        props.load(in);
        in.close();
        
        Random random =new Random();
        
        // Only randomize product NAMES, not codes
        if (props.getProperty("blindslatproductname") != null) {
        	props.setProperty("blindslatproductname", "Blind salt" + randomAlphaNum(random, 2) + (100+random.nextInt(900)));
        }
        if (props.getProperty("blindfabricproductname") != null) {
        	props.setProperty("blindfabricproductname", "Blind fabric" + randomAlphaNum(random, 2) + (100+random.nextInt(900)));
        }
        if (props.getProperty("shutterproductname") != null) {
        	props.setProperty("shutterproductname", "Shutter" + randomAlphaNum(random, 2) + (100+random.nextInt(900)));
        }
        
        FileOutputStream out=new FileOutputStream(filePath);
        props.store(out, "Randomized product NAMES only");
        out.close();
        System.out.println("✅ Product names randomized successfully.");
	}
	
	// Separate methods per product type (names only)
	public static void randomizeBlindFabricName() throws IOException {
		String filePath = "src//main//resources//Productname.properties";
		Properties props=new Properties();
		FileInputStream in= new FileInputStream(filePath);
		props.load(in);
		in.close();
		Random random = new Random();
		props.setProperty("blindfabricproductname", "Blind fabric" + randomAlphaNum(random, 1) + (100+random.nextInt(900)));
		FileOutputStream out=new FileOutputStream(filePath);
		props.store(out, "Randomized blind fabric NAME only");
		out.close();
	}
	
	public static void randomizeBlindSlatName() throws IOException {
		String filePath = "src//main//resources//Productname.properties";
		Properties props=new Properties();
		FileInputStream in= new FileInputStream(filePath);
		props.load(in);
		in.close();
		Random random = new Random();
		props.setProperty("blindslatproductname", "Blind salt" + randomAlphaNum(random, 1) + (100+random.nextInt(900)));
		FileOutputStream out=new FileOutputStream(filePath);
		props.store(out, "Randomized blind slat NAME only");
		out.close();
	}
	
	public static void randomizeShutterName() throws IOException {
		String filePath = "src//main//resources//Productname.properties";
		Properties props=new Properties();
		FileInputStream in= new FileInputStream(filePath);
		props.load(in);
		in.close();
		Random random = new Random();
		props.setProperty("shutterproductname", "Shutter" + randomAlphaNum(random, 1) + (100+random.nextInt(900)));
		FileOutputStream out=new FileOutputStream(filePath);
		props.store(out, "Randomized shutter NAME only");
		out.close();
	}
	  private static String randomAlphaNum(Random random, int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }
}
