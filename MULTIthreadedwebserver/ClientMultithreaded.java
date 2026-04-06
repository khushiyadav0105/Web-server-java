import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;

public class ClientMultithreaded {

    public Runnable getRunnable() {
        return new Runnable() {
            @Override
            public void run() {
                try {
                    int port = 9000;

                    InetAddress address = InetAddress.getByName("localhost");

                    Socket socket = new Socket(address, port);

                    PrintWriter toSocket = new PrintWriter(
                            socket.getOutputStream(), true
                    );

                    BufferedReader fromSocket = new BufferedReader(
                            new InputStreamReader(socket.getInputStream())
                    );

                    toSocket.println("Hello from the client");

                    String line = fromSocket.readLine();

                    System.out.println("Response: " + line);

                    toSocket.close();
                    fromSocket.close();
                    socket.close();

                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        };
    }

    public static void main(String[] args) {
        ClientMultithreaded client = new ClientMultithreaded();

        for (int i = 0; i < 5; i++) {
            Thread thread = new Thread(client.getRunnable());
            thread.start();
        }
    }
}