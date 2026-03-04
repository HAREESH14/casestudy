package udp6;

import java.io.FileOutputStream;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.Inet6Address;

public class UdpServer {

    public static void main(String[] args) {

        int port = 9090;
        String saveFilePath = "received_file.txt";

        DatagramSocket socket = null;
        FileOutputStream fileOutputStream = null;

        try {

            String ipv6Address = IPv6AddressFetcher.getIPv6Address();

            
            System.out.println("Using address: " + ipv6Address);

            socket = new DatagramSocket(port, Inet6Address.getByName(ipv6Address));

            System.out.println("Server started");

            
            byte[] buffer = new byte[8];

            fileOutputStream = new FileOutputStream(saveFilePath);

            while (true) {

                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

                socket.receive(packet);

                
                fileOutputStream.write(packet.getData());

                
                fileOutputStream.flush();

                
                String sender = new String(packet.getAddress().getHostAddress());

                
                System.out.println("Packet received from " + sender);
                System.out.println("Packet size: " + packet.getLength());
                System.out.println("Writing data...");
                System.out.println("--------------------------");
            }

        } catch (Exception e) {

            
            System.out.println("Error occurred");

        }

        
    }
}