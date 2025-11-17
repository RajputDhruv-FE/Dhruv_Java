import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class TestServer{
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(6000);
        Socket s = ss.accept();
        BufferedReader br = new BufferedReader(new InputStreamReader(s.getInputStream()));
        String line = br.readLine();
        String[] data = line.split(",");
        int sum = 0;
        for(String l :data){
            int num = Integer.parseInt(l);
            sum+=num;
        }
        PrintWriter pw = new PrintWriter(s.getOutputStream(),true);
        pw.println("Average is: "+(sum/data.length));

    }
}