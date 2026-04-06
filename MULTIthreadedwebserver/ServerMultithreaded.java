import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.function.Consumer;

public class ServerMultithreaded {

    public Consumer<Socket> getConsumer(){
        return (clientSocket)->{
            try{
                PrintWriter toClient = new PrintWriter(clientSocket.getOutputStream(),true);
                toClient.println("Hello from the server");
                toClient.close();
                clientSocket.close();
            }catch(IOException ex){
                ex.printStackTrace();

            }
        };
    }
    public static void main(String[] args) {
      int port = 9000;
      ServerMultithreaded server = new ServerMultithreaded();
      try{
        ServerSocket socket = new ServerSocket(port);
        // socket.setSoTimeout(20000);
        System.out.println("Server is listening on port " + port);

        while (true) {
            Socket acceptedConnection = socket.accept();
            Thread thread = new Thread(()->server.getConsumer().accept(acceptedConnection));
            thread.start();

            
        }

      } 
      catch (IOException ex){
        ex.printStackTrace();
      } 
    }
}