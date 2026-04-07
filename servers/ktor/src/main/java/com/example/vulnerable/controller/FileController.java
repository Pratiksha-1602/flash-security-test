package com.example.vulnerable.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/**
 * Controller with path traversal, file upload, and zip slip vulnerabilities.
 */
public class FileController {

    private static final String UPLOAD_DIR = "/var/uploads/";
    private static final String BASE_DIR = "/var/app/data/";

    // CWE-22: Path Traversal
    public byte[] downloadFile(HttpServletRequest request) throws IOException {
        String filename = request.getParameter("file");
        File file = new File(BASE_DIR + filename);
        return Files.readAllBytes(file.toPath());
    }

    // CWE-22: Path Traversal variant
    public String readFileContent(String userProvidedPath) throws IOException {
        return new String(Files.readAllBytes(Paths.get(userProvidedPath)));
    }

    // CWE-434: Unrestricted File Upload
    public String uploadFile(String filename, byte[] fileContent) throws IOException {
        File uploadedFile = new File(UPLOAD_DIR + filename);
        try (FileOutputStream fos = new FileOutputStream(uploadedFile)) {
            fos.write(fileContent);
        }
        return "File uploaded: " + filename;
    }

    // CWE-73: External Control of File Name or Path
    public void serveFile(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String fileName = request.getParameter("name");
        File file = new File("/app/documents/" + fileName);
        if (file.exists()) {
            response.setContentType("application/octet-stream");
            response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");
            FileInputStream fis = new FileInputStream(file);
            OutputStream os = response.getOutputStream();
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                os.write(buffer, 0, bytesRead);
            }
            fis.close();
        }
    }

    // CWE-22: Zip Slip vulnerability
    public void extractZip(InputStream zipStream, String destDir) throws IOException {
        ZipInputStream zis = new ZipInputStream(zipStream);
        ZipEntry entry;
        while ((entry = zis.getNextEntry()) != null) {
            // VULNERABLE: No validation of entry name
            File outFile = new File(destDir, entry.getName());
            if (entry.isDirectory()) {
                outFile.mkdirs();
            } else {
                outFile.getParentFile().mkdirs();
                try (FileOutputStream fos = new FileOutputStream(outFile)) {
                    byte[] buffer = new byte[1024];
                    int len;
                    while ((len = zis.read(buffer)) > 0) {
                        fos.write(buffer, 0, len);
                    }
                }
            }
            zis.closeEntry();
        }
        zis.close();
    }

    // CWE-377: Insecure Temporary File
    public File createTempFile(String content) throws IOException {
        File tempFile = new File("/tmp/app_temp_" + System.currentTimeMillis() + ".txt");
        try (FileWriter writer = new FileWriter(tempFile)) {
            writer.write(content);
        }
        tempFile.setReadable(true, false);
        tempFile.setWritable(true, false);
        return tempFile;
    }
}
