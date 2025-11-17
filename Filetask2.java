import java.io.*;
public class Filetask2{
    public static void main(String[] args) throws IOException {
        FileInputStream f1 = new FileInputStream("text.txt");
        FileOutputStream f2 = new FileOutputStream("text2.txt");

        int d;
        while((d=f1.read())!= -1){
            f2.write(d);
        }
        System.out.println("File copy done");
        f1.close();
        f2.close();

    }
}