import java.net.*;
import java.io.*;
public class Client {
    public void run() throws UnknownHostException, IOException {
        String serverName = "localhost";
        int port = 8010;
        InetAddress serverAddress = InetAddress.getByName(serverName);
        Socket socket = new Socket(serverAddress, port);
        PrintWriter toServer = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader fromServer = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        toServer.println("Hello from Client!");
        String response = fromServer.readLine();
        System.out.println("Server says: " + response);
        toServer.close();
        fromServer.close();
        socket.close();
        
    }
    public static void main(String[] args) {
        Client client = new Client();
        try {
            client.run();
        } catch (UnknownHostException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace(); }
    }
}

