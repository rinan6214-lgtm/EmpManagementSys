package com.ems.util;

import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class DependencyDownloader {
    public static void main(String[] args) {
        // Direct links to the official Maven repositories
        String mailUrl = "https://repo1.maven.org/maven2/com/sun/mail/javax.mail/1.6.2/javax.mail-1.6.2.jar";
        String activationUrl = "https://repo1.maven.org/maven2/javax/activation/activation/1.1.1/activation-1.1.1.jar";
        
        // Target directory inside your Eclipse project
        String targetDir = "src/main/webapp/WEB-INF/lib/";

        System.out.println("Starting downloads...");
        
        try {
            // Ensure the lib directory exists
            Files.createDirectories(Paths.get(targetDir));
            
            // Download JavaMail
            downloadFile(mailUrl, targetDir + "javax.mail.jar");
            
            // Download Activation
            downloadFile(activationUrl, targetDir + "activation.jar");
            
            System.out.println("\nSuccess! Both JARs have been installed.");
            System.out.println("IMPORTANT: Right-click your project in Eclipse and click 'Refresh' so Eclipse sees the new files.");
            
        } catch (Exception e) {
            System.err.println("Download failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void downloadFile(String fileUrl, String targetPath) throws Exception {
        System.out.println("Fetching: " + fileUrl);
        URL url = new URL(fileUrl);
        Path target = Paths.get(targetPath);
        
        try (InputStream in = url.openStream()) {
            Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Saved to: " + target.toAbsolutePath());
        }
    }
}