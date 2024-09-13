import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.file.Files;
import java.util.Date;

public class Worker extends Thread {

    Socket socket;

    public Worker(Socket socket) {
        this.socket = socket;

    }

    private void sendErrorResponse(PrintWriter pr, String errorMessage, FileOutputStream logOut) throws IOException {
        // System.out.println(errorMessage);
        String s = "<html><head></head><body><h1>" +
                errorMessage + "</h1></body></html>";

        String response = "HTTP/1.0 " + errorMessage + "\r\nServer: Java HTTP Server: 1.0\r\nDate: " + new Date()
                + "\r\n" + "Content-Type: text/html" + "\r\n" +
                "Content-Length: " + s.length() + "\r\n\r\n";

        pr.write(response);
        pr.write(s + "\r\n");

        pr.flush();
        logOut.write(response.getBytes());
        logOut.close();
        socket.close();
    }

    private void sendDirectoryResponse(OutputStream out, File directory, FileOutputStream logOut) throws IOException {

        StringBuilder directoryListing = new StringBuilder();
        directoryListing.append("<html><head><title>Directory Listing</title></head><body>");
        directoryListing.append("<h1>Directory Listing for " + directory.getName() + "</h1>");
        directoryListing.append("<ul>");

        File[] files = directory.listFiles();
        if (files != null) {
            for (File file : files) {
                String name = file.getName();

                // System.out.println(name);

                if (file.isFile())
                    directoryListing.append(
                            "<li><a target=\"_blank\" href=\"" + "/" + file.getPath() + "\">" + name + "</a></li>");
                else {
                    directoryListing
                            .append("<li><b><i><a href=\"" + "/" + file.getPath() + "\">" + name + "</a></i></b></li>");

                }
            }
        }

        directoryListing.append("</ul>");
        directoryListing.append("</body></html>");
        // System.out.println(directoryListing);

        PrintWriter pr = new PrintWriter(out, true);

        String response = "HTTP/1.0 200 OK\r\nServer: Java HTTP Server: 1.0\r\nDate: " + new Date()
                + "\r\n" + "Content-Type: text/html" + "\r\n" +
                "Content-Length: " + directoryListing.length() + "\r\n\r\n";

        pr.write(response);
        pr.write(directoryListing.toString() + "\r\n");
        pr.flush();
        pr.close();
        logOut.write(response.getBytes());
        socket.close();
        logOut.close();
    }

    private void sendTextFileResponse(OutputStream out, File file, String contentType, FileOutputStream logOut)
            throws IOException {
        PrintWriter pr = new PrintWriter(out, true);

        StringBuilder fileContent = new StringBuilder();
        BufferedReader fileReader = new BufferedReader(new FileReader(file));
        String line;
        while ((line = fileReader.readLine()) != null) {

            fileContent.append(line).append("\n");
        }
        fileReader.close();

        StringBuilder content = new StringBuilder();
        content.append(
                "<html><head><title>File Content</title></head><body><h1 style=\"color:black;\">Displaying Content of "
                        + file.getName() + "</h1>" + fileContent.toString() + "</body></html>");

        String response = "HTTP/1.0 200 OK\r\nServer: Java HTTP Server: 1.0\r\nDate: " + new Date()
                + "\r\n" + "Content-Type: text/html" + "\r\n" +
                "Content-Length: " + content.length() + "\r\n\r\n";
        pr.write(response);
        pr.write(content.toString() + "\r\n");
        logOut.write(response.getBytes());
        pr.flush();
        pr.close();
        logOut.close();
        socket.close();
    }

    private void sendBinaryFileResponse(OutputStream out, File file, String contentType, FileOutputStream logOut)
            throws IOException {

        PrintWriter pr = new PrintWriter(out, true); // Auto-flush enabled
        String response = "HTTP/1.0 200 OK\r\nServer: Java HTTP Server: 1.0\r\nDate: " + new Date()
                + "\r\n" + "Content-Type: " + contentType + "\r\n" +
                "Content-Length: " + file.length() + "\r\n\r\n";

        pr.write(response);
        pr.flush();
        logOut.write(response.getBytes());
        logOut.close();

        FileInputStream fileIn = new FileInputStream(file);
        byte[] buffer = new byte[4096];
        int bytesRead;
        while ((bytesRead = fileIn.read(buffer)) != -1) {
            out.write(buffer, 0, bytesRead); // Write file content to output stream
        }

        fileIn.close();

        out.flush();
        socket.close();
    }

    public void run() {
        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter pr = new PrintWriter(socket.getOutputStream());
            OutputStream out = socket.getOutputStream();
            String input = in.readLine();
            File logFile = new File("./log.txt");
            logFile.createNewFile();
            FileOutputStream logOut = new FileOutputStream(logFile, true);

            String logRequest = "HTTP REQUEST: " + input + "\nHTTP RESPONSE:\n";
            logOut.write(logRequest.getBytes());

            if (input == null || (!input.startsWith("GET") && !input.startsWith("UPLOAD"))) {

                sendErrorResponse(pr, "400 Bad Request", logOut);
                return;
            }

            // System.out.println(input);
            String[] inputParts = input.split(" ");
            if (inputParts.length < 2) {
                sendErrorResponse(pr, "400 Bad Request", logOut);
                return;
            }
            if (inputParts[0].equals("GET")) {
                String fileName = "." + inputParts[1];

                if (fileName.isEmpty()) {
                    sendErrorResponse(pr, "400 Bad Request: No file specified", logOut);
                    return;
                }
                // System.out.println(fileName);
                File file = new File(fileName);
                if (file.isDirectory()) {
                    sendDirectoryResponse(out, file, logOut);
                } else if (!file.exists()) {
                    sendErrorResponse(pr, "404 Not Found: File not found!", logOut);
                } else {

                    String contentType = Files.probeContentType(file.toPath());
                    // System.out.println(contentType);

                    if (contentType != null && file.getName().substring(file.getName().lastIndexOf(".")+1).equalsIgnoreCase("txt")) {

                        sendTextFileResponse(out, file, contentType, logOut);
                    } else if (contentType.startsWith("image")) {

                        sendBinaryFileResponse(out, file, contentType, logOut);
                    } else {
                        String response = "HTTP/1.0 200 OK\r\nServer: Java HTTP Server: 1.0\r\nDate: " + new Date()
                                + "\r\n" + "Content-Type: " + contentType + "\r\n" +
                                "Content-Length: " + file.length() + "\r\n"
                                + "Content-Disposition: attachment; filename=\"" + file.getName() + "\"\r\n\r\n";
                        pr.write(response);
                        pr.flush();
                        logOut.write(response.getBytes());

                        FileInputStream fileIn = new FileInputStream(file);
                        byte[] buffer = new byte[4096];
                        int bytesRead;
                        while ((bytesRead = fileIn.read(buffer)) != -1) {
                            out.write(buffer, 0, bytesRead);
                        }

                        fileIn.close();

                        out.flush();

                        socket.close();

                    }
                }
            } else {

                String input2 = in.readLine();
                int contentLength = Integer.parseInt(input2.split(" ")[1]);

                File folder = new File("uploaded");
                if (!folder.exists()) {
                    boolean isFolder = folder.mkdir();
                    if (isFolder)
                        System.out.println("folder created successfully!");
                    else {
                        System.out.println("Failed to create folder!");
                    }

                } else {
                    // System.out.println("Folder already exists");
                }
                if (!inputParts[1].contains(".txt") && !inputParts[1].contains(".png")
                        && (!inputParts[1].contains(".jpg")) && (!inputParts[1].contains(".jpeg"))
                        && (!inputParts[1].contains(".mp4"))) {
                    System.out.println("Error: invalid name/format");
                    sendErrorResponse(pr, "400 Bad request Error: invalid name/format", logOut);
                    in.close();
                    out.close();
                    socket.close();
                } else {
                    File file = new File(folder, inputParts[1]);
                    if (file.exists()) {

                        InputStream inputStream = socket.getInputStream();
                        byte[] buffer = new byte[4096];
                        int bytesRead;

                        while ((bytesRead = inputStream.read(buffer)) != -1) {
                            contentLength -= bytesRead;

                            if (contentLength <= 0)
                                break;
                            // System.out.println("hh");
                        }

                        sendErrorResponse(pr,
                                "400 Bad Request: Mentioned file name already exists, upload another file", logOut);

                    } else {
                        FileOutputStream fileOut = new FileOutputStream(file);
                        InputStream inputStream = socket.getInputStream();
                        byte[] buffer = new byte[4096];
                        int bytesRead;

                        while ((bytesRead = inputStream.read(buffer)) != -1) {
                            contentLength -= bytesRead;

                            fileOut.write(buffer, 0, bytesRead);
                            if (contentLength <= 0)
                                break;
                            // System.out.println("hh");
                        }
                        fileOut.flush();

                        // System.out.println("before");
                        String response = "HTTP/1.0 200 OK\r\nServer: Java HTTP Server: 1.0\r\nDate: " + new Date()
                                + "\r\n" + "Content-Type: " + Files.probeContentType(file.toPath()) + "\r\n" +
                                "Content-Length: " + file.length() + "\r\n\r\n";
                        // System.out.println(response);
                        pr.write(response);
                        pr.write("Successfully uploaded" + "\r\n");
                        pr.flush();
                        logOut.write(response.getBytes());
                        logOut.flush();
                        logOut.close();
                        inputStream.close();
                        fileOut.close();
                        in.close();
                        out.close();
                        socket.close();
                    }

                }

            }

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}
