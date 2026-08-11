package Initilaizer;

import org.testng.ITestContext;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DBConnectionManager {

    private static Connection connection = null;
    private static String currentKey = "";
    
    // Store credentials to reconnect if connection dies
    private static String savedUrl      = "";
    private static String savedUsername = "";
    private static String savedPassword = "";

    public static Connection getConnection(ITestContext context) throws Exception {
        String companyName = context.getAttribute("companyname").toString();
        String env = ConfigReader.get("environment").toUpperCase();
        String key = env + "_" + companyName;

        String url, username, password;

        switch (env) {
            case "LIVE":
                url      = "jdbc:mariadb://52.64.48.206:3306/" + companyName;
                username = "testautomation";
                password = "Jk6Rejf0EKZIN@g5";
                break;
            case "TEST":
                url      = "jdbc:mariadb://3.6.71.59:3306/" + companyName;
                username = "testingautomation";
                password = "Zfky3u7EmMzW1vR8";
            	
            	
//                url      = "jdbc:mariadb://13.126.13.221:3306/" + companyName;
//                username = "testingautomation";
//                password = "pd1liGSCU0O36Gs9";
                
                break;
            case "LOCAL":
                url      = "jdbc:mariadb://3.6.173.181:3306/" + companyName;
                username = "testingautomation";
                password = "IvVq5a1X6pbR61Oc";
                break;
            default:
                throw new Exception("Invalid environment: " + env);
        }

        // Save credentials for reconnect
        savedUrl      = url;
        savedUsername = username;
        savedPassword = password;

        // If connection is alive and same DB → reuse it
        if (isConnectionAlive() && currentKey.equals(key)) {
            return connection;
        }

        // Otherwise create a fresh connection
        Class.forName("org.mariadb.jdbc.Driver");
        connection = DriverManager.getConnection(savedUrl, savedUsername, savedPassword);
        currentKey = key;
        System.out.println("DB connection opened for: " + key);
        return connection;
        
    }

    // Validates connection with a lightweight ping
    private static boolean isConnectionAlive() {
        try {
            if (connection == null || connection.isClosed()) {
                return false;
            }
            // isValid(timeoutSeconds) sends a ping to the server
            // much safer than just checking isClosed()
            return connection.isValid(3);
        } catch (Exception e) {
            return false;
        }
    }

    // Call this in @AfterSuite
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                connection = null;
                currentKey = "";
                System.out.println("DB connection closed.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}