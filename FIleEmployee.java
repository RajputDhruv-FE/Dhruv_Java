import java.io.*;

public class FIleEmployee{
    public static void main(String[] args) throws IOException {
        FileReader fs = new FileReader ("Emp.txt");
        BufferedReader br = new BufferedReader(fs);
        // BufferedWriter bw = new BufferedWriter(new FileWriter("archive.txt",true));
        PrintWriter pw = new PrintWriter("archive.txt");

        String line;
        
        while((line = br.readLine()) != null){
            // System.err.println(line);
            String[] data = line.split(" ");
            if(data[data.length - 1].equals("good")){
                
                // bw.write(line+"\n");
                pw.println(line);
                pw.flush();
                
            }
        }
       
        
        // bw.close();
        br.close();
        fs.close();
        pw.close();
        
    }
} 