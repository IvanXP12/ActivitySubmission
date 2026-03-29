package com.bems.util;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import javax.servlet.http.Part;

public class FileUploadUtil {
    
    public static String uploadFile(Part filePart, String uploadPath, String prefix) {
        if (filePart == null || filePart.getSize() == 0) {
            return null;
        }
        
        try {
            String fileName = extractFileName(filePart);
            String fileExtension = fileName.substring(fileName.lastIndexOf("."));
            String newFileName = prefix + "_" + System.currentTimeMillis() + fileExtension;
            
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }
            
            String filePath = uploadPath + File.separator + newFileName;
            
            try (InputStream input = filePart.getInputStream();
                 OutputStream output = new FileOutputStream(filePath)) {
                
                byte[] buffer = new byte[1024];
                int bytesRead;
                while ((bytesRead = input.read(buffer)) != -1) {
                    output.write(buffer, 0, bytesRead);
                }
            }
            
            return newFileName;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    private static String extractFileName(Part part) {
        String contentDisposition = part.getHeader("content-disposition");
        String[] items = contentDisposition.split(";");
        for (String item : items) {
            if (item.trim().startsWith("filename")) {
                return item.substring(item.indexOf("=") + 2, item.length() - 1);
            }
        }
        return "";
    }
    
    public static boolean deleteFile(String uploadPath, String fileName) {
        if (fileName == null || fileName.isEmpty()) {
            return false;
        }
        
        try {
            File file = new File(uploadPath + File.separator + fileName);
            if (file.exists()) {
                return file.delete();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
