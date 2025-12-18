import java.net.*;
import java.io.*;

public class Server {

    public void run() throws IOException {
        int port = 8010;
        ServerSocket serverSocket = new ServerSocket(port);

        System.out.println("Server is listening on port " + port);

        while (true) {
            try {
                Socket acceptedSocket = serverSocket.accept();

                PrintWriter toClient =
                        new PrintWriter(acceptedSocket.getOutputStream(), true);

                toClient.println("Welcome to the server!");

                Thread.sleep(5); // 🔑 critical

                toClient.close();
                acceptedSocket.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        try {
            new Server().run();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
