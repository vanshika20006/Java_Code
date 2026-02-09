
            // Connect to server on same lapto            
import java.net.*;
import java.io.*;

public class Client {
    public static void main(String[] args) {
        try {
            
            Socket socket = new Socket("10.64.50.228", 5000);

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            out.println("Hello Server, this is Vanshika your Client");

            String reply = in.readLine();
            System.out.println("Server replied: " + reply);

            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
