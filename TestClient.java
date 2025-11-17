import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.*;

public class TestClient{
    public static void main(String[] args) throws IOException {
        Socket s = new Socket("localhost",6000);
        PrintWriter pw = new PrintWriter(s.getOutputStream(),true);
        pw.println("10,15,48,98,26,73");
        BufferedReader br = new BufferedReader(new InputStreamReader(s.getInputStream()));
        String line = br.readLine();
        System.out.println("Message from server: "+line);
        s.close();
       
        

    }
}