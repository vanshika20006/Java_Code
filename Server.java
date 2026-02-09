import java.net.*;
import java.io.*;

public class Server {
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Server started... Waiting for client");

            Socket socket = serverSocket.accept();
            System.out.println("Client connected");

            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            String msg = in.readLine();
            System.out.println("Client says: " + msg);

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            out.println("Hello Client, message received");

            socket.close();
            serverSocket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
