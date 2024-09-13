import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Client implements Runnable {
    private Socket socket;
    private PrintWriter pr;
    private OutputStream out;
    private String fileName;

    public Client(Socket socket, PrintWriter pr, OutputStream out, String fileName) {
        this.socket = socket;
        this.pr = pr;
        this.out = out;
        this.fileName = fileName;
    }

    @Override
    public void run() {
        try {

            if (!fileName.endsWith(".txt") && !fileName.endsWith(".png")
                    && (!fileName.endsWith(".jpg")) && (!fileName.endsWith(".jpeg"))
                    && (!fileName.endsWith(".mp4"))) {
                System.out.println("Error: invalid name/format\nEnter valid name/format:");
                pr.write("UPLOAD " + fileName+"\r\n");
                pr.write("Content-Length: 0"+"\r\n");
                pr.write("\r\n");
                pr.flush();
                pr.close();
            
                return;
            }

            File file = new File("./" + fileName);
            if (!file.exists()) {
                System.out.println("File " + fileName + " does not exist. Try for another file:\n");
              
                return;
            }

            else {
                FileInputStream fileIn = new FileInputStream(file);

                pr.write("UPLOAD " + fileName+"\r\n");
                pr.write("Content-Length: "+file.length()+"\r\n");
 //System.out.println(file.length());
                pr.write("\r\n");
                pr.flush();

                Thread.sleep(100);
              
               
                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead = fileIn.read(buffer)) != -1) {
                    out.write(buffer, 0, bytesRead);
                  
                }
                out.flush();
               
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                String serverResponse = in.readLine();
                System.out.println("Server response: " + serverResponse+":\n");
                fileIn.close();
                out.close();
                pr.close();
              }
            socket.close();
            
            
      
           

        

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InterruptedException e) {
           
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {

            Socket socket;
            PrintWriter pr;
            OutputStream out;

            System.out.print("Enter filename to upload (or type 'exit' to quit): \n");
            while (true) {
                
                String fileName = sc.nextLine();

                if (fileName.equalsIgnoreCase("exit")) {
                    System.out.println("Exiting program.");
                    break;
                }

                try {

                    socket = new Socket("localhost", 5048);
                    pr = new PrintWriter(socket.getOutputStream(), true);
                    out = socket.getOutputStream();

                    Thread t = new Thread(new Client(socket, pr, out, fileName));
                    t.start();

                } catch (IOException e) {
                    System.out.println("Error connecting to the server: " + e.getMessage());
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            sc.close();
        }
    }
}
