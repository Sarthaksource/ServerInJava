import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.*;
import java.util.function.Consumer;

public class Server
{
    public Consumer<Socket> getConsumer()
    {
        return (clientSocket)->{
          try
          {
              PrintWriter toClient = new PrintWriter(clientSocket.getOutputStream());
              toClient.println("Hello from server!");
              toClient.close();
              clientSocket.close();
          }
          catch(IOException e)
          {
              e.printStackTrace();
          }
        };
    }

    public void run() throws IOException
    {
        int port = 8010;
        try {
            ServerSocket socket = new ServerSocket(port);
            socket.setSoTimeout(10000);
            while (true) {
                System.out.println("Server is listening on port: " + port);
                Socket acceptedConnection = socket.accept();
                Thread thread = new Thread(()->this.getConsumer().accept(acceptedConnection));
                thread.start();
            }
        } catch (RuntimeException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args)
    {
        Server server = new Server();
        try
        {
            server.run();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}