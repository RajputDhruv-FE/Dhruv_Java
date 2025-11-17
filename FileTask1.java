import java.io.*;
public class FileTask1{
    public static void main(String[] args) throws IOException{
        FileInputStream f1 = new FileInputStream("FileTask1.java");
        int d;
        for(int i = 0 ; i<30;i++){
            d= f1.read();
            System.out.print((char)d);
        }
        f1.skip(10);
        while((d=f1.read())!= -1){
            System.out.print((char)d);
        }
    }
}