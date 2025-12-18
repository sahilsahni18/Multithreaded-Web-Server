import java.net.ServerSocket;
import java.net.Socket;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.function.Consumer;

public class Server {

    public Consumer<Socket> getConsumer() {
        return (clientSocket) -> {
            try {
                System.out.println(
                    "Connection established with " +
                    clientSocket.getRemoteSocketAddress()
                );

                PrintWriter toClient =
                    new PrintWriter(clientSocket.getOutputStream(), true);

                toClient.println("Hello from the server!");

                toClient.close();
                clientSocket.close();

            } catch (IOException e) {
                e.printStackTrace();
            }
        };
    }

    public static void main(String[] args) {
        int port = 8010;
        Server server = new Server();

        try {
            ServerSocket serverSocket = new ServerSocket(port);
            serverSocket.setSoTimeout(10000);

            while (true) {
                try {
                    System.out.println("Server is listening on port " + port);

                    Socket acceptedSocket = serverSocket.accept();

                    Thread thread = new Thread(() -> 
                        server.getConsumer().accept(acceptedSocket)
                    );

                    thread.start();

                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
