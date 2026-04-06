import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ServerThreadpool {
    
    public static void handleClient(Socket client) {
        try {
            System.out.println("Client connected: " + client.getInetAddress());

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(client.getInputStream())
            );

            PrintWriter out = new PrintWriter(
                    client.getOutputStream(), true
            );

            // Read message from client
            String msg = in.readLine();
            System.out.println("Received: " + msg);

            // Send response
            out.println("Hello from Thread Pool Server!");

            client.close();
            System.out.println("Client disconnected");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        int port = 8080;

        // Create thread pool with 10 threads
        ExecutorService pool = Executors.newFixedThreadPool(10);

        try {
            ServerSocket serverSocket = new ServerSocket(port);
            System.out.println("Server started on port " + port + "...");

            while (true) {
                Socket client = serverSocket.accept();

                // Submit task to thread pool
                pool.execute(() -> handleClient(client));
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Graceful shutdown
            pool.shutdown();
        }
    }
}
