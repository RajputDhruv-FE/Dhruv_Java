import java.io.*;

public class CopyTable{
    public static void main(String[] args) throws IOException {
        FileInputStream fs = new FileInputStream("table.txt");
        BufferedReader br = new BufferedReader(new InputStreamReader(fs));
        FileOutputStream f2 = new FileOutputStream("table2.txt");
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(f2));

        String line = "";
        int i = 1;
        while ((line = br.readLine())!= null) { 
            bw.write(line+"+ 2 = "+(i*10+2)+"\n");
            System.out.println(line+" + 2 = "+(i*10+2));
            i++;
        }
        bw.close();
        fs.close();
        f2.close();
        
    }
}