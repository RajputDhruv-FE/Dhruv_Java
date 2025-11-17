import java.io.*;

public class Characterwriting{
    public static void main(String[] args) {
        try {
            if(args.length<=0){
                System.err.println("enter the file name");
                System.exit(0);
            }
            File f = new File(args[0]);
            if(f.exists()){
                System.out.println("file "+args[0]+" already exists");
                System.exit(0);
            }
            FileWriter fw = new FileWriter(f);
            fw.write("we are third semester students");
            fw.close();
        } catch (IOException e) {
        }
    }
}