/*
Problem 10 - File and Input Reader Stream Level 1
Write a program to read raw bytes from a file using InputStream and write them to another file using OutputStream.
Hint => 
1. Open the source with FileInputStream and the destination with FileOutputStream.
2. Read bytes into a buffer and write the buffer to the destination in a loop.
3. Close both streams and print the number of bytes copied.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Copies binary data byte-wise (buffered) from source to destination using byte streams; reports bytes copied.

*/ 

import java.io.*;

public class CopyBytesInputOutputStream {
    /* 
     * Multi-line comment:
     * FileInputStream and FileOutputStream handle raw bytes, suitable for any file type including images.
     * Data is moved in a buffer chunk for efficiency rather than one byte at a time.
     * Reports the total number of bytes copied after both streams are closed.
     */
    public static void main(String[] args) {
        // Handle the error and show what happened.
        String source = "data.txt";
        String destination = "datacopy.bin";
        byte[] buffer = new byte[1024];
        int totalBytes = 0;
        try (FileInputStream fis = new FileInputStream(source);
             FileOutputStream fos = new FileOutputStream(destination)) {
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
                totalBytes += bytesRead;
            }
            System.out.println("Bytes copied : " + totalBytes);
            System.out.println("File copied from " + source + " to " + destination);
        } catch (FileNotFoundException e) {
            System.out.println("Source file not found: " + source);
        } catch (IOException e) {
            System.out.println("Error copying file: " + e.getMessage());
        }
    }
}
