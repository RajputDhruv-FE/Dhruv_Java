
import java.io.*;
import java.net.*;
import java.util.*;

public class serverChat {

    public static void main(String[] args) throws IOException {

        List<Socket> clients = new ArrayList<>();
        ServerSocket ss = new ServerSocket(6000);

        while (true) {

            Socket s = ss.accept();
            System.out.println("connected");
            clients.add(s);

            new Thread(() -> {
                try {
                    BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                    String msg;
                      String clientIP = s.getInetAddress().getHostAddress();
                    while ((msg = in.readLine()) != null) {
                        System.out.println("Received: " + msg);
                        for (Socket client : clients) {
                            if (client != s) { // Don't send the message back to the sender
                                PrintWriter out = new PrintWriter(client.getOutputStream(), true);
                                out.println(msg);
                            }
                        }
                    }

                } catch (Exception e) {
                    System.out.println(e);
                }

            }).start();
        }

    }
}
