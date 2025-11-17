import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.*;

public class ServerSocketPaper{
    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(6000);
            Socket s = ss.accept();
            System.out.println("Connection established");
            DataInputStream di = new  DataInputStream(s.getInputStream());
            String str = di.readUTF();
            System.out.println("Message from client: "+str);
            Double radius = Double.parseDouble(str);
            Double area = 3.14*radius*radius;
            DataOutputStream dout = new DataOutputStream(s.getOutputStream());
          
            dout.writeUTF("Area of circle with radius "+radius+" is "+area);
        } catch (Exception e) {
        }
    }
}   