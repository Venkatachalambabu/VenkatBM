package Initilaizer;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ZohoUploader {

    // Upload file to Zoho WorkDrive
    public static String uploadToZoho(String filePath, String accessToken, String folderId, String suiteName, String existingFileId) throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            System.out.println("❌ File not found: " + filePath);
            return null;
        }

        // Add suite name + timestamp for uniqueness
        String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("MM-dd_HH-mm"));
        String fileName = suiteName + "_Report_" + ts + ".html";
        String boundary = "----Boundary" + System.currentTimeMillis();
        String LINE_FEED = "\r\n";

        // Choose correct API URL (override if file exists)
        String apiUrl;
        if (existingFileId != null && !existingFileId.isEmpty()) {
            apiUrl = "https://workdrive.zoho.com/api/v1/upload?override=true&file_id=" + existingFileId;
        } else {
            apiUrl = "https://workdrive.zoho.com/api/v1/upload?parent_id=" + folderId;
        }

        // Setup connection
        HttpURLConnection connection = (HttpURLConnection) new URL(apiUrl).openConnection();
        connection.setDoOutput(true);
        connection.setUseCaches(false);
        connection.setRequestMethod("POST");
        connection.setRequestProperty("Authorization", "Zoho-oauthtoken " + accessToken);
        connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
        connection.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + boundary);

        // Write multipart request
        try (OutputStream output = connection.getOutputStream();
             PrintWriter writer = new PrintWriter(new OutputStreamWriter(output, "UTF-8"), true)) {

            writer.append("--").append(boundary).append(LINE_FEED);
            writer.append("Content-Disposition: form-data; name=\"content\"; filename=\"" + fileName + "\"").append(LINE_FEED);
            writer.append("Content-Type: text/html").append(LINE_FEED);
            writer.append(LINE_FEED).flush();

            try (FileInputStream inputStream = new FileInputStream(file)) {
                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead = inputStream.read(buffer)) != -1) {
                    output.write(buffer, 0, bytesRead);
                }
            }

            output.flush();
            writer.append(LINE_FEED);
            writer.append("--").append(boundary).append("--").append(LINE_FEED);
            writer.flush();
        }

        // Handle response
        int responseCode = connection.getResponseCode();
        System.out.println("🌐 Zoho Response Code: " + responseCode);

        if (responseCode == 200 || responseCode == 201) {
            BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = in.readLine()) != null) {
                response.append(line);
            }
            in.close();

            System.out.println("✅ Zoho Upload Successful!");
//            System.out.println("🪶 Response: " + response);

            String responseStr = response.toString();
            String fileId = null;

            // Try to extract resource_id
            if (responseStr.contains("\"resource_id\"")) {
                int idStart = responseStr.indexOf("\"resource_id\":\"") + 15;
                int idEnd = responseStr.indexOf("\"", idStart);
                fileId = responseStr.substring(idStart, idEnd);
            }

            // Fallback to permalink
            if (fileId == null && responseStr.contains("\"Permalink\":\"")) {
                int linkStart = responseStr.indexOf("\"Permalink\":\"") + 13;
                int linkEnd = responseStr.indexOf("\"", linkStart);
                String permalink = responseStr.substring(linkStart, linkEnd);
                System.out.println("🌐 Permalink found: " + permalink);
                return permalink;
            }

            // Construct link if resource_id found
            if (fileId != null && !fileId.isEmpty()) {
                String fileLink = "https://workdrive.zoho.com/file/" + fileId;
//                System.out.println("🌐 Uploaded File URL: " + fileLink);
                return fileLink;
            } else {
                System.out.println("⚠️ Uploaded, but could not extract file ID from response.");
                return responseStr;
            }

        } else {
            System.out.println("❌ Zoho Upload Failed! Code: " + responseCode);
            try (BufferedReader err = new BufferedReader(new InputStreamReader(connection.getErrorStream()))) {
                String line;
                System.out.println("🔍 Error Response from Zoho:");
                while ((line = err.readLine()) != null) {
                    System.out.println(line);
                }
            }
            return null;
        }
    }
}
