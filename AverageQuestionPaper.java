import java.io.*;

public class AverageQuestionPaper{
    public static void main(String[] args) throws IOException {
       FileInputStream f1 = new FileInputStream("text2.txt");
       BufferedReader br = new BufferedReader(new InputStreamReader(f1));
       String line;
       int sum = 0;
       int count = 0;
       while((line= br.readLine())!= null){
        String[] data = line.split(" ");
        for(String l : data){
            try {
                  int num = Integer.parseInt(l);
                  sum+=num;
                  count++;

            } catch (Exception e) {
            }
        }
       }
       System.err.println("Average is: "+(sum/count));
       
    }
}