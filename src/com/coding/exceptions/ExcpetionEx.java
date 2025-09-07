package com.coding.exceptions;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.AccessDeniedException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ExcpetionEx {

    private static void readFile() throws IOException {
        //src/com/coding/exceptions/app.txt
        Path path = Path.of("src/com/coding/exceptions/app.txt");
        String line = Files.readString(path);
        System.out.println(line);
    }

    private static void readFileWithBufferReader() {
        Path path = Path.of("src/com/coding/exceptions/app.txt");
        try {
            BufferedReader bufferedReader = Files.newBufferedReader(path);
            String line;
            while ((line = bufferedReader.readLine()) != null) {

                System.out.println(line);

            }
        }/*catch (Exception e){
            throw new RuntimeException(e);
        }*/
        catch (IOException e) { //getting Compile time error because IOException is Sub class of Exception
            throw new RuntimeException(e);
        }

    }

    private static void readFileWithBufferReaderTryWithResource() {
        Path path = Path.of("src/com/coding/exceptions/app.txt");
        try (BufferedReader bufferedReader = Files.newBufferedReader(path)) {
            String line = null;
            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) throws IOException {
        readFile();
        readFileWithBufferReader();
        readFileWithBufferReaderTryWithResource();
    }
}
