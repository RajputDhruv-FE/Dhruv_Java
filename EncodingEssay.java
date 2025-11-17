
import java.io.*;

public class EncodingEssay {

    public static void main(String[] args) throws IOException {
        String str = "Hello World";

        OutputStreamWriter osw = new OutputStreamWriter(new FileOutputStream("encoded.txt"), "UTF-16");
        osw.write(str);
        osw.flush();   // IMPORTANT
        osw.close();  


        InputStreamReader isr = new InputStreamReader(new FileInputStream("encoded.txt"), "UTF-16");

        int ch;
        while ((ch = isr.read()) != -1) {
            System.out.print((char) ch);
        }
        isr.close();

    }
}
