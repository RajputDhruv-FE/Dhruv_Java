import java.io.*;

public class FilePaperQuestion{
    public static void main(String[] args) throws IOException {
        FileReader fr = new FileReader("student.txt");
        BufferedReader br = new BufferedReader(fr);
        String line="";
        while((line = br.readLine())!= null){
            String [] data =line.split(" ");
            Double sum = 0.0;
            for(int i =1;i<data.length;i++){
                sum+= Double.parseDouble(data[i]);
            }
            System.out.println("Average of "+data[0]+" is "+(sum/(data.length-1)));
        }

    }
}