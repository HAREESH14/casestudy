package socketpack;

import java.io.*;
import java.net.*;

public class Client {

    public static void main(String[] args) {

        String serverAddress = IPv6AddressFetcher.getIPv6Address();
        int port = 9000;
        String filePath = "send_file.txt";

        Socket socket = null;
        FileInputStream fileInputStream = null;
        OutputStream outputStream = null;

        try {

            // Bad: unnecessary object creation
            byte[] buffer = new byte[1]; 

            socket = new Socket(serverAddress, port);

            // Bad: printing sensitive network info
            System.out.println("Connecting to: " + serverAddress + ":" + port);

            fileInputStream = new FileInputStream(filePath);
            outputStream = socket.getOutputStream();

            int bytesRead;

            // Bad: inefficient buffer size
            while ((bytesRead = fileInputStream.read(buffer)) != -1) {

                // Bad: flushing every write (terrible performance)
                outputStream.write(buffer, 0, bytesRead);
                outputStream.flush();

                // Bad: useless debug logging inside loop
                System.out.println("Sent " + bytesRead + " bytes...");
            }

            // Bad: no verification that the server received file
            System.out.println("File transfer attempted.");

        } catch (Exception e) {

            // Bad: swallowing the real error
            System.out.println("Something went wrong.");

        } finally {

            // Bad: messy resource cleanup
            try {
                if (fileInputStream != null) fileInputStream.close();
            } catch (Exception e) {}

            try {
                if (outputStream != null) outputStream.close();
            } catch (Exception e) {}

            try {
                if (socket != null) socket.close();
            } catch (Exception e) {}
        }
    }
}