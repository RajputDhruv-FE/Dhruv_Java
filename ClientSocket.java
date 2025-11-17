import java.io.*;
import java.net.Socket;

public class ClientSocket{
    public static void main(String[] args) {
        System.out.println("Client Socket Program");
        try {
            Socket s = new Socket("localhost",6000);
            System.out.println("Connection established");
            DataOutputStream dout = new DataOutputStream(s.getOutputStream());
            dout.writeUTF("5");
            DataInputStream din = new DataInputStream(s.getInputStream());
            String str = din.readUTF();
            System.out.println("Message from server: "+str);
        } catch (Exception e) {
        }
    }
}