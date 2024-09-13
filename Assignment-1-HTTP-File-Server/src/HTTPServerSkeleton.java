import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;


public class HTTPServerSkeleton {
    static final int PORT = 5048;

 
    
    public static void main(String[] args) throws IOException {
        
        try (ServerSocket serverConnect = new ServerSocket(PORT)) {
            System.out.println("Server started.\nListening for connections on port : " + PORT + " ...\n");

      
            int i=1;
            while(true)
            {
                Socket s = serverConnect.accept();
                System.out.println("Client "+i+" connected");
                i++;
                Thread worker=new Worker(s);
                worker.start();

                
            }
      // serverConnect.close();
        }
        
    }
    
}
