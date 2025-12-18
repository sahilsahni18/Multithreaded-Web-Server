import java.net.Socket;
import java.net.InetAddress;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Client {

    public Runnable getRunnable() {
        return new Runnable() {
            @Override
            public void run() {
                try {
                    String serverName = "localhost";
                    int port = 8010;

                    InetAddress serverAddress =
                        InetAddress.getByName(serverName);

                    Socket socket =
                        new Socket(serverAddress, port);

                    PrintWriter toServer =
                        new PrintWriter(socket.getOutputStream(), true);

                    BufferedReader fromServer =
                        new BufferedReader(
                            new InputStreamReader(socket.getInputStream())
                        );

                    toServer.println("Hello from Client!");

                    String response = fromServer.readLine();
                    System.out.println("Server says: " + response);

                    toServer.close();
                    fromServer.close();
                    socket.close();

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };
    }

    public static void main(String[] args) {
        Client client = new Client();

        for (int i = 0; i < 100; i++) {
            Thread thread = new Thread(client.getRunnable());
            thread.start();
        }
    }
}
