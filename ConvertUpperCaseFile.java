import java.io.*;

public class ConvertUpperCaseFile{
    public static void main(String[] args)throws Exception {
        FileInputStream fs = new FileInputStream("create.txt");
        BufferedReader br = new BufferedReader(new InputStreamReader(fs));
        int d;
        int count=0;
        String s="";
        while((s=br.readLine())!=null){
            count+=s.length();
            String up = s.toUpperCase();
            System.out.println(up);
        }
       
    }
}